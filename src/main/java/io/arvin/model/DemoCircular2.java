package io.arvin.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import lombok.Getter;

@Component
@Getter
public class DemoCircular2 {
 private DemoCircular circular;

 @Autowired
 public DemoCircular2(DemoCircular circular){
    this.circular = circular;
 }
}
