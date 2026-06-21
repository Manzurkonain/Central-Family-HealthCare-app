package com.manzur.service.impl;

import com.manzur.entity.Appointment;
import com.manzur.repository.AppointmentRepository;
import com.manzur.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;

    @Override
    public Appointment createAppointment(Appointment appointment) {
        if (appointment.getStatus() == null) {
            appointment.setStatus("SCHEDULED");
        }
        return appointmentRepository.save(appointment);
    }

    @Override
    public List<Appointment> getAppointments(UUID userId) {
        return appointmentRepository.findByUserId(userId);
    }

    @Override
    public Appointment updateAppointment(UUID appointmentId, Appointment appointmentDetails) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found with id: " + appointmentId));
        appointment.setDoctorName(appointmentDetails.getDoctorName());
        appointment.setHospitalName(appointmentDetails.getHospitalName());
        appointment.setAppointmentDate(appointmentDetails.getAppointmentDate());
        appointment.setStatus(appointmentDetails.getStatus());
        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment cancelAppointment(UUID appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found with id: " + appointmentId));
        appointment.setStatus("CANCELLED");
        return appointmentRepository.save(appointment);
    }
}
