module lib {
    exports lib;

    requires app;

    provides app.Hello with lib.HelloImpl;

}
