package com.fitness.tracker.visitor;


public interface Element {
    void accept(Visitor visitor);
}