package lib;

import app.Hello;

public class HelloImpl implements Hello {
    @Override
    public String hello() {
        return "Hello, SPI";
    }
}
