package com.manzur.service;

import com.manzur.entity.Reminder;
import java.util.List;
import java.util.UUID;

public interface ReminderService {
    Reminder createReminder(Reminder reminder);
    List<Reminder> getReminders(UUID medicineId);
    Reminder markAsTaken(UUID reminderId);
    Reminder markAsSkipped(UUID reminderId);
    void deleteReminder(UUID reminderId);
}
