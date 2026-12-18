package com.sample;

/**
 * 
 * jar --create --file=mlib/hello.jar --main-class=com.sample.Main -C mods/hello
 * .(そのディレクトリ内の全ファイルを対象にする)
 * 
 * --create JARファイルを作成
 * --file 作成するJARファイル名を指定
 * --main-class メインクラスを指定
 * -C 指定したディレクトリに移動して処理
 * . 現在のディレクトリ内のファイルを対象にする
 * 
 * java --module-path mlib -m hello
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}
