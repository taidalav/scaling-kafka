#!/usr/bin/env sh

# This is a Gradle wrapper startup script for Unix/Linux

# Determine the Java command to use to start the JVM.
if [ -n "$JAVA_HOME" ] ; then
    JVM_EXEC="$JAVA_HOME/bin/java"
else
    JVM_EXEC="java"
fi

# Retrieve the directory in which this script is located.
PRG="$0"
while [ -h "$PRG" ] ; do
    ls=`ls -ld "$PRG"`
    link=`expr "$ls" : '.*-> \(.*\)$' 2>/dev/null`
    if expr "$link" : '/.*' > /dev/null 2>&1 ; then
        PRG="$link"
    else
        PRG=`dirname "$PRG"`"/$link"
    fi
done

SCRIPT_DIR=`dirname "$PRG"`
SCRIPT_DIR=`cd "$SCRIPT_DIR" && pwd`

APP_HOME=$SCRIPT_DIR

# Start the JVM.
exec "$JVM_EXEC" -classpath "$APP_HOME/gradle/wrapper/gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain "$@"
