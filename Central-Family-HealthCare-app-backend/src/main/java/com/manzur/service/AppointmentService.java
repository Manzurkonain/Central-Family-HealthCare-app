package com.manzur.service;

import com.manzur.entity.Appointment;
import java.util.List;
import java.util.UUID;

public interface AppointmentService {
    Appointment createAppointment(Appointment appointment);
    List<Appointment> getAppointments(UUID userId);
    Appointment updateAppointment(UUID appointmentId, Appointment appointmentDetails);
    Appointment cancelAppointment(UUID appointmentId);
}
