/**
 * javac -d .\classes\lib .\src\Lib\module-info.java
 * .\src\Lib\com\sample\lib\Lib.java
 * 
 * jar cvf .\mods\lib.jar -C .\classes\lib .
 * 
 * javac --module-path .\mods\ -d .\classes\client .\src\Client\module-info.java
 * .\src\Client\com\sample\client\Main.java
 * 
 * --module-path .\mods\ は、依存するモジュール（今回ならLib.jar）を探す場所。
 * 
 * jar cvf .\mods\client.jar -C .\classes\client\ .
 * 
 * java --module-path .\mods\ --module Client/com.sample.client.Main
 * 
 * 
 * 
 * c JARを新規作成
 * v 処理内容を表示
 * f JARファイル名を指定
 */
module Lib {
    exports com.sample.lib;
}
