package com.mycompany.rahul.Assignment1;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {


    private final Frosting frosting;

    private final Syrup syrup;

    public CakeBaker(@Qualifier("chocolate") Frosting frosting, Syrup syrup){
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void bakeCake(){
        String f = frosting.getFrostingType();
        String s = syrup.getSyrupType();

        System.out.println("Frosting type: " + f);
        System.out.println("Syrup type: " + s);
    }
}
