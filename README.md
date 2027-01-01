# Hyperbola (Eclipse Rich Client Platform book)

## About

Hyperbola chat client from the book Eclipse Rich Client Platform, with the book's reference code and the Smack XMPP library.

## Context

Hyperbola is the example application of the book *Eclipse Rich Client Platform: Designing, Coding, and Packaging Java Applications* by Jeff McAffer and Jean-Michel Lemieux (Addison-Wesley, 2005). The book builds the application chapter by chapter.

This repository has these folders:

- [`org.eclipsercp.hyperbola`](org.eclipsercp.hyperbola): the Hyperbola plug-in, made by following the book. It has the contacts view, a chat editor, a login dialog, actions to add a contact and to start a chat, and a preference page.
- [`smack.testing`](smack.testing): an RCP application that tests the Smack library. It connects to an XMPP server, logs in and sends a chat message.
- [`org.jivesoftware.smack`](org.jivesoftware.smack): the Smack 3.1.0 library as a plug-in, with its documentation and API reference.
- [`tags`](tags): the reference code of the book for two stages of Hyperbola. `org.eclipsercp.hyperbola` is the stage before XMPP, and `org.eclipsercp.hyperbola-xmpp` is the stage that uses Smack.

## Hyperbola plug-in

![The Hyperbola Login dialog](doc/hyperbola-eclipse-rcp-book.png)

When Hyperbola starts, it shows the **Hyperbola Login** dialog. The dialog has a user ID, a server and a password, with sample values. The plug-in does not connect to a server. [`ContactsView`](org.eclipsercp.hyperbola/src/org/eclipsercp/hyperbola/views/ContactsView.java) shows sample contacts that it makes with the [`model`](org.eclipsercp.hyperbola/src/org/eclipsercp/hyperbola/model) classes.

## Run Hyperbola on macOS

These steps use macOS on Apple silicon and the latest release of the [Eclipse platform](https://download.eclipse.org/eclipse/downloads/). Step 2 finds the latest release. Step 4 finds the Java version that this release needs.

Before you start, clone this repository. Do all the steps in the same terminal window.

1. Make an empty folder and go to it:

   ```sh
   mkdir hyperbola-run
   cd hyperbola-run
   ```

2. Find the name of the latest Eclipse release:

   ```sh
   ECLIPSE_BUILD=$(curl -s https://download.eclipse.org/eclipse/downloads/data.json | grep -oE 'R-[0-9.]+-[0-9]{12}' | head -1)
   ECLIPSE_VERSION=$(echo "$ECLIPSE_BUILD" | cut -d- -f2)
   echo "$ECLIPSE_BUILD"
   ```

3. Download the Eclipse platform and extract it:

   ```sh
   curl -L -O "https://download.eclipse.org/eclipse/downloads/drops4/$ECLIPSE_BUILD/eclipse-platform-$ECLIPSE_VERSION-macosx-cocoa-aarch64.tar.gz"
   tar -xzf "eclipse-platform-$ECLIPSE_VERSION-macosx-cocoa-aarch64.tar.gz"
   ```

4. Find the Java version that Eclipse needs, and find a JDK for it:

   ```sh
   ECLIPSE="$PWD/Eclipse.app/Contents/Eclipse"
   JAVA_VERSION=$(grep -o 'requiredJavaVersion=[0-9]*' "$ECLIPSE/eclipse.ini" | cut -d= -f2)
   JDK_HOME=$(/usr/libexec/java_home -v "$JAVA_VERSION+")
   JDK_VERSION=$("$JDK_HOME/bin/java" -XshowSettings:properties -version 2>&1 | awk -F' = ' '/java.specification.version/ {print $2}')
   echo "Eclipse needs Java $JAVA_VERSION. The JDK is version $JDK_VERSION: $JDK_HOME"
   ```

   The JDK version must be equal to or more than the Java version. If it is less, install a JDK of the necessary version, for example from [Amazon Corretto](https://aws.amazon.com/corretto/) or [Eclipse Temurin](https://adoptium.net/temurin/releases/). Then do this step again. If no applicable JDK is installed, `java_home` gives a different JDK and shows no error. If you extracted the JDK from a `.tar.gz` file, set `JDK_HOME` to its `Contents/Home` folder after this step.

5. Set `REPO` to the path of your clone:

   ```sh
   REPO=~/hyperbola-eclipse-rcp-book
   ```
6. Compile the plug-in:

   ```sh
   PLUGIN="$REPO/org.eclipsercp.hyperbola"
   ECLIPSE_JARS=$(find "$ECLIPSE/plugins" -name '*.jar' | tr '\n' ':')
   mkdir -p build/classes
   "$JDK_HOME/bin/javac" -nowarn -cp "$ECLIPSE_JARS" -d build/classes $(find "$PLUGIN/src" -name '*.java')
   ```

7. Make the plug-in jar and copy it to the `dropins` folder of Eclipse:

   ```sh
   (cd "$PLUGIN" && cp -R plugin.xml META-INF plugin_customization.ini splash.bmp icons branding "$OLDPWD/build/classes/")
   (cd build/classes && "$JDK_HOME/bin/jar" cfm ../org.eclipsercp.hyperbola_1.0.0.jar META-INF/MANIFEST.MF .)
   mkdir -p "$ECLIPSE/dropins"
   cp build/org.eclipsercp.hyperbola_1.0.0.jar "$ECLIPSE/dropins/"
   ```

   The files in the jar are the files that `build.properties` of the plug-in names.

8. Start Hyperbola:

   ```sh
   Eclipse.app/Contents/MacOS/eclipse -vm "$JDK_HOME/lib/libjli.dylib" -application org.eclipsercp.hyperbola.application -product org.eclipsercp.hyperbola.org_eclipsercp_hyperbola_product -data "$PWD/workspace"
   ```

   Use the two options `-application` and `-product`. Without `-application`, Eclipse starts its own workbench.

9. If the window does not come to the front, click **Eclipse** in the Dock.

These steps were tested on macOS 26.7 with Eclipse 4.42 and Temurin JDK 25.0.5.

Known limitations:

- These steps do not run `smack.testing` or the code in `tags`. They need an XMPP server.
- The product has the ID `org_eclipsercp_hyperbola_product`, so the product ID in step 9 has underscores.

## Credits

- The code of Hyperbola and the reference code in [`tags`](tags) are from the book by Jeff McAffer and Jean-Michel Lemieux. The files have the notice "Copyright (c) 2005 Jean-Michel Lemieux, Jeff McAffer and others" and are under the [Eclipse Public License 1.0](https://www.eclipse.org/legal/epl-v10.html).
- [Smack](https://www.igniterealtime.org/projects/smack/) 3.1.0 in [`org.jivesoftware.smack`](org.jivesoftware.smack) is from Jive Software, under the [Apache License 2.0](org.jivesoftware.smack/apache-license-2.0.txt). The folder also has the classes of XPP3 1.1.4c, JZlib and JSTUN that come with Smack, and the [GNU GPL 2](org.jivesoftware.smack/gnu-public-license-2.txt) file from the Smack download.
