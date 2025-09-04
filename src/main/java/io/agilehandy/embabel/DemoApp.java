/*
 * Copyright 2024-2025 Embabel Software, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.agilehandy.embabel;

import com.embabel.agent.config.annotation.EnableAgents;
import com.embabel.agent.config.annotation.LoggingThemes;
import com.vaadin.flow.component.dependency.NpmPackage;
import io.agilehandy.embabel.agent.Customer;
import io.agilehandy.embabel.agent.CustomerRepository;
import io.agilehandy.embabel.agent.RepairConfig;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
@EnableConfigurationProperties(RepairConfig.class)
@EnableAgents(loggingTheme = LoggingThemes.STAR_WARS)
@NpmPackage(value = "lumo-css-framework", version = "^4.0.10")
@NpmPackage(value = "line-awesome", version = "1.3.0")
class DemoApp {
    public static void main(String[] args) {
        SpringApplication.run(DemoApp.class, args);
    }

    @Bean
    public CommandLineRunner clr(CustomerRepository repository) {
        return e -> {
            Customer c1 = new Customer("Sam Roe", "100 N. Main St Chicago, IL 60606", "john@doe.com", "123-456-789", "Master room shower handle broken");
            Customer c2 = new Customer("Jane Doe", "1601 S. Lamar St Austin, TX 78731", "jane@doe.com", "987-654-321", "Kitchen sink clogging");
            repository.add(c1);
            repository.add(c2);
        };
    }


}