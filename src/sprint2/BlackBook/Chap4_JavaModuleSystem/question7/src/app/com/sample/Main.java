package com.sample;

import com.example.internal.Secret;

/**
 * 
 * --add-exports モジュール名/パッケージ名=公開先モジュール名
 * javac --module-path mods --add-exports lib/com.example.internal=app -d
 * mods/app src/app/module-info.java src/app/com/sample/Main.java
 * 
 * --add-exports lib/com.example.internal=app
 * libモジュールのcom.example.internalパッケージをappモジュールに公開する
 * 
 * java --module-path mods --add-exports lib/com.example.internal=app -m
 * app/com.sample.Main
 * 
 * 
 * 
 */
public class Main {
    public static void main(String[] args) {
        new Secret().hello();
    }
}