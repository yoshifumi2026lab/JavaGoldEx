/**
 * javac -d .\classes\lib .\src\Lib\module-info.java
 * .\src\Lib\com\sample\lib\Lib.java
 * 
 * jar cvf .\mods\lib.jar -C .\classes\lib .
 * 
 * javac --module-path .\mods\ -d .\classes\client .\src\Client\module-info.java
 * .\src\Client\com\sample\client\Main.java
 * 
 * jar cvf .\mods\client.jar -C .\classes\client\ .
 * 
 * java --module-path .\mods\ --module Client/com.sample.client.Main
 * 
 * 
 */
module Lib {
    exports com.sample.lib;
}
