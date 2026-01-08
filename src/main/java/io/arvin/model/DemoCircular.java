package io.arvin.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import lombok.Getter;

@Component
@Getter
public class DemoCircular {
private DemoCircular2 circular;
 @Autowired
 public DemoCircular(DemoCircular2 circular){
    this.circular = circular;
 }
}
