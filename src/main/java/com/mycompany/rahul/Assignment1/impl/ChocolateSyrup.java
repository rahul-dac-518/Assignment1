package com.mycompany.rahul.Assignment1.impl;

import com.mycompany.rahul.Assignment1.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
//@Qualifier("chocolate")
@ConditionalOnProperty(name = "syrup.type" , havingValue = "chocolate")
public class ChocolateSyrup implements Syrup {

    @Override
    public String getSyrupType() {
        return "Chocolate Syrup";
    }
}
