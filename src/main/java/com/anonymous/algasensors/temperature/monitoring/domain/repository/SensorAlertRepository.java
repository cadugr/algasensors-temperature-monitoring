package com.anonymous.algasensors.temperature.monitoring.domain.repository;

import com.anonymous.algasensors.temperature.monitoring.domain.model.SensorAlert;
import com.anonymous.algasensors.temperature.monitoring.domain.model.SensorId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorAlertRepository extends JpaRepository<SensorAlert, SensorId> {
}
