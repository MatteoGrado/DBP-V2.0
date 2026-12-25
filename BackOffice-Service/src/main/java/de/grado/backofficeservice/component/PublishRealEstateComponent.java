package de.grado.backofficeservice.component;

import de.grado.backofficeservice.service.RealEstateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
@Slf4j
public class PublishRealEstateComponent
{
    private final RealEstateService realEstateService;

    @Scheduled(fixedRate = 1, timeUnit = TimeUnit.DAYS)
    public void publish()
    {
        log.info("Publishing real estate information");
        realEstateService.publishCheck();
    }
}
