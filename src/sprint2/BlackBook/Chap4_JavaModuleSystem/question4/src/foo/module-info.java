/**
 * com.testパッケージのファイルをコンパイル
 * javac -d .\mods\foo\ .\src\foo\module-info.java .\src\foo\com\test\Lib.java
 */
module foo {
    exports com.test;
}
