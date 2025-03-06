package com.github.xiongdi.id.generator;

public interface IdGenerator {
    Object generate();

    IdType idType();
}
