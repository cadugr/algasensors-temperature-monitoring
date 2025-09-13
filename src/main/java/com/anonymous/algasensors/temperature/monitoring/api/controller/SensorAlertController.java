package com.anonymous.algasensors.temperature.monitoring.api.controller;

import com.anonymous.algasensors.temperature.monitoring.api.model.SensorAlertInput;
import com.anonymous.algasensors.temperature.monitoring.api.model.SensorAlertOutput;
import com.anonymous.algasensors.temperature.monitoring.domain.model.SensorAlert;
import com.anonymous.algasensors.temperature.monitoring.domain.model.SensorId;
import com.anonymous.algasensors.temperature.monitoring.domain.repository.SensorAlertRepository;
import io.hypersistence.tsid.TSID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/sensors/{sensorId}/alert")
@RequiredArgsConstructor
public class SensorAlertController {

    private final SensorAlertRepository sensorAlertRepository;

    @GetMapping
    public SensorAlertOutput getSensorAlert(@PathVariable TSID sensorId) {
        SensorAlert sensorAlert = sensorAlertRepository.findById(new SensorId(sensorId))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return convertToRepresentationModel(sensorAlert);
    }

    @PutMapping
    public SensorAlertOutput updateOrCreate (@PathVariable TSID sensorId,
                                     @RequestBody SensorAlertInput input) {
        SensorAlert sensorAlert = SensorAlert.builder()
                .sensorId(new SensorId(sensorId))
                .maxTemperature(input.getMaxTemperature())
                .minTemperature(input.getMinTemperature())
                .build();
        sensorAlert = sensorAlertRepository.save(sensorAlert);
        return convertToRepresentationModel(sensorAlert);

    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove (@PathVariable TSID sensorId) {
        SensorAlert sensorAlert = sensorAlertRepository.findById(new SensorId(sensorId))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        sensorAlertRepository.delete(sensorAlert);
    }

    private SensorAlertOutput convertToRepresentationModel(SensorAlert sensorAlert) {
        return SensorAlertOutput.builder()
                .id(sensorAlert.getSensorId().getValue())
                .maxTemperature(sensorAlert.getMaxTemperature())
                .minTemperature(sensorAlert.getMinTemperature())
                .build();
    }

}
