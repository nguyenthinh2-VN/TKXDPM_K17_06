package com.cgm.config;

import com.cgm.Nhan2SoPresenter;
import nhan2so.InputBoundary;
import nhan2so.Nhan2So;
import nhan2so.Nhan2SoControl;
import nhan2so.OutputBoundary;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    
    @Bean
    public Nhan2So nhan2So() {
        return new Nhan2So();
    }
    
    @Bean
    public OutputBoundary outputBoundary() {
        return new Nhan2SoPresenter();
    }
    
    @Bean
    public InputBoundary inputBoundary(OutputBoundary outputBoundary, Nhan2So nhan2So) {
        return new Nhan2SoControl(outputBoundary, nhan2So);
    }
}
