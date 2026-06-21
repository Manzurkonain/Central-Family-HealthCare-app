package com.manzur.service.impl;

import com.manzur.entity.Reminder;
import com.manzur.enums.Status;
import com.manzur.repository.ReminderRepository;
import com.manzur.service.ReminderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ReminderServiceImpl implements ReminderService {

    private final ReminderRepository reminderRepository;

    @Override
    public Reminder createReminder(Reminder reminder) {
        reminder.setReminderStatus(Status.PENDING);
        return reminderRepository.save(reminder);
    }

    @Override
    public List<Reminder> getReminders(UUID medicineId) {
        return reminderRepository.findByMedicineId(medicineId);
    }

    @Override
    public Reminder markAsTaken(UUID reminderId) {
        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new IllegalArgumentException("Reminder not found with id: " + reminderId));
        reminder.setReminderStatus(Status.TAKEN);
        return reminderRepository.save(reminder);
    }

    @Override
    public Reminder markAsSkipped(UUID reminderId) {
        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new IllegalArgumentException("Reminder not found with id: " + reminderId));
        reminder.setReminderStatus(Status.SKIPPED);
        return reminderRepository.save(reminder);
    }

    @Override
    public void deleteReminder(UUID reminderId) {
        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new IllegalArgumentException("Reminder not found with id: " + reminderId));
        reminderRepository.delete(reminder);
    }
}
