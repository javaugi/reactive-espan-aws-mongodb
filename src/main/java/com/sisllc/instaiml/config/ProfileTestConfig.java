/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.config;

import java.io.Serializable;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Profiles;

@Profile(ProfileTestConfig.TEST_PROFILE)
@Configuration
public class ProfileTestConfig implements Serializable {
    private static final long serialVersionUID = 35238717363L;
    public static final String TEST_PROFILE = "test";
    public static final Profiles TEST_PROFILES = Profiles.of("test", "default", "DEFAULT", "dev", "mongo", "qa", "staging", "snapshot");
}
