package com.github.xiongdi.id.generator;

public interface NumberIdGenerator extends IdGenerator {
    @Override
    Number generate();
}
