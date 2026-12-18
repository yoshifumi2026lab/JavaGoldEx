/**
 * 
 * --module-path mods：モジュールの配置場所を指定
 * -m hello：実行するモジュールを指定
 * /com.sample.Main：実行するメインクラスを指定
 * エントリーポイント（Entry Point）＝プログラムの実行開始地点
 * 
 * -m は --module の省略形
 * -m モジュール名/メインクラスの完全修飾名
 */
module hello {
    requires foo;
}