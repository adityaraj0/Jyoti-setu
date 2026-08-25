package com.adityaraj.jyoti_setu.repository;

import com.adityaraj.jyoti_setu.entity.Astrologer;
import com.adityaraj.jyoti_setu.entity.Meeting;
import com.adityaraj.jyoti_setu.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MeetingRepo extends JpaRepository<Meeting, Long> {
    List<Meeting> findByUser(User user);
    List<Meeting> findByAstrologer(Astrologer astrologer);

}
