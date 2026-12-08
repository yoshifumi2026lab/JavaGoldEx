/**
 * 
 * Module2を利用するモジュールにも、Module3への依存関係を伝播させる
 */

module module2 {
    requires transitive module3;

    exports com.sample.service;
}
