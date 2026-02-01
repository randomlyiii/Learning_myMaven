package com.itheima;

// 替换成 JUnit 4+ 的正确导入
import org.junit.Test;
import org.junit.Assert;

public class DemoTest {

    @Test // 这是 JUnit 4+ 的注解，无需继承 TestCase
    public void testSay() {
        Demo d = new Demo();
        String ret = d.say("itheima");
        Assert.assertEquals("hello itheima", ret);
    }
}