/**
 * 
 * Module2を利用するモジュールにも、Module3への依存関係を伝播させる
 */

module module2 {
    requires transitive module3;
    requires java.management;
    requires java.sql;

    exports com.sample.service;
}
