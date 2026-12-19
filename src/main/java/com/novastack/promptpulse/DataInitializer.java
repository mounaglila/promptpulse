
package com.novastack.promptpulse;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.novastack.promptpulse.model.*;
import com.novastack.promptpulse.repository.*;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
@Configuration
public class DataInitializer {

	@Bean
	CommandLineRunner initializeData(
	    EngineerRepository engineers,
	    LlmModelRepository models,
	    UsageLogRepository usages,
	    PlatformTransactionManager transactionManager
	) {
	    TransactionTemplate transactionTemplate =
	        new TransactionTemplate(transactionManager);

	    return args -> transactionTemplate.executeWithoutResult(status -> {

            Engineer nour = engineers.findAll().stream()
                .filter(e -> "Nour Ben Salem".equals(e.getFullName()))
                .findFirst().orElseGet(() -> {
                    Engineer e = new Engineer();
                    e.setFullName("Nour Ben Salem");
                    e.setEmail("nour.bensalem@novastack.com");
                    e.setTeam("Platform");
                    e.setMonthlyTokenLimit(10000L);
                    e.setActive(true);
                    return engineers.save(e);
                });

            Engineer yassine = engineers.findAll().stream()
                .filter(e -> "Yassine Trabelsi".equals(e.getFullName()))
                .findFirst().orElseGet(() -> {
                    Engineer e = new Engineer();
                    e.setFullName("Yassine Trabelsi");
                    e.setEmail("yassine.trabelsi@novastack.com");
                    e.setTeam("Data");
                    e.setMonthlyTokenLimit(16000L);
                    e.setActive(true);
                    return engineers.save(e);
                });

            Engineer meriem = engineers.findAll().stream()
                .filter(e -> "Meriem Jlassi".equals(e.getFullName()))
                .findFirst().orElseGet(() -> {
                    Engineer e = new Engineer();
                    e.setFullName("Meriem Jlassi");
                    e.setEmail("meriem.jlassi@novastack.com");
                    e.setTeam("Security");
                    e.setMonthlyTokenLimit(8000L);
                    e.setActive(true);
                    return engineers.save(e);
                });

            LlmModel chatgpt =
                getOrCreateModel(models, "OpenAI", "ChatGPT");

            LlmModel claude =
                getOrCreateModel(models, "Anthropic", "Claude");

            LlmModel deepseek =
                getOrCreateModel(models, "DeepSeek", "DeepSeek");

            nour.getModels().add(chatgpt);
            nour.getModels().add(claude);

            yassine.getModels().add(claude);

            meriem.getModels().add(deepseek);
            meriem.getModels().add(claude);

            engineers.save(nour);
            engineers.save(yassine);
            engineers.save(meriem);

            if (usages.count() == 0) {

                addUsage(usages, nour, chatgpt,
                    4000, 1000, "Code review");

                addUsage(usages, nour, claude,
                    1500, 500, "Documentation");

                addUsage(usages, yassine, claude,
                    3000, 1000, "Log analysis");

                addUsage(usages, meriem, deepseek,
                    3000, 1000, "Security audit");

                addUsage(usages, meriem, claude,
                    3000, 1000, "Incident summary");
            }
	    });
    }

    private LlmModel getOrCreateModel(
        LlmModelRepository repository,
        String provider,
        String name
    ) {

        return repository.findAll().stream()
            .filter(m -> provider.equals(m.getProvider())
                && name.equals(m.getModelName()))
            .findFirst()
            .orElseGet(() -> {
                LlmModel model = new LlmModel();
                model.setProvider(provider);
                model.setModelName(name);
                model.setActive(true);
                return repository.save(model);
            });
    }

    private void addUsage(
        UsageLogRepository repository,
        Engineer engineer,
        LlmModel model,
        long input,
        long output,
        String purpose
    ) {

        UsageLog usage = new UsageLog();
        usage.setEngineer(engineer);
        usage.setModel(model);
        usage.setInputTokens(input);
        usage.setOutputTokens(output);
        usage.setPurpose(purpose);
        usage.setUsedAt(LocalDateTime.now());

        repository.save(usage);
    }
}
