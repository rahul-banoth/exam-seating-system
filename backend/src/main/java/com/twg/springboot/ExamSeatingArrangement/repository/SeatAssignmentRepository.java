/*package com.twg.springboot.ExamSeatingArrangement.repository;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatAssignmentRepository extends JpaRepository<SeatAssignment, Long> {

    boolean existsByExamAndRoomNoAndSeatNo(Exam exam, String roomNo, String seatNo);

    int countByExamAndRoomNo(Exam exam, String roomNo);

    boolean existsByExamAndStudent(Exam exam, Student student);

    List<SeatAssignment> findByExam(Exam exam);
    
    
 // Inside SeatAssignmentRepository.java
    List<SeatAssignment> findByStudent_RollNo(String rollNo);


    List<SeatAssignment> findByStudent(Student student);

    List<SeatAssignment> findByStudentRollno(String rollNo);

    List<SeatAssignment> findByStudentRollnoAndExam(String rollNo, Exam exam);
}

*/
/*
package com.twg.springboot.ExamSeatingArrangement.repository;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SeatAssignmentRepository extends JpaRepository<SeatAssignment, Long> {

    boolean existsByExamAndRoomNoAndSeatNo(Exam exam, String roomNo, String seatNo);

    int countByExamAndRoomNo(Exam exam, String roomNo);

    boolean existsByExamAndStudent(Exam exam, Student student);

    List<SeatAssignment> findByExam(Exam exam);

    // Inside SeatAssignmentRepository.java
    List<SeatAssignment> findByStudent_RollNo(String rollNo);

    List<SeatAssignment> findByStudent(Student student);

    List<SeatAssignment> findByStudentRollno(String rollNo);

    List<SeatAssignment> findByStudentRollnoAndExam(String rollNo, Exam exam);

    // ✅ New method for avoiding duplicate seat assignment in same exam session
    boolean existsByExamAndRoomNoAndSeatNoAndExamTypeAndStartExam(
            Exam exam,
            String roomNo,
            String seatNo,
            String examType,
            LocalDateTime startExam
    );
}
*/

package com.twg.springboot.ExamSeatingArrangement.repository;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SeatAssignmentRepository extends JpaRepository<SeatAssignment, Long> {

    boolean existsByExamAndRoomNoAndSeatNo(Exam exam, String roomNo, String seatNo);

    int countByExamAndRoomNo(Exam exam, String roomNo);

    boolean existsByExamAndStudent(Exam exam, Student student);

    List<SeatAssignment> findByExam(Exam exam);

    List<SeatAssignment> findByStudent_RollNo(String rollNo);

    List<SeatAssignment> findByStudent(Student student);

    List<SeatAssignment> findByStudentRollno(String rollNo);

    List<SeatAssignment> findByStudentRollnoAndExam(String rollNo, Exam exam);

    // ✅ New method for avoiding duplicate seat assignment in same exam session
    boolean existsByExamAndRoomNoAndSeatNoAndExamTypeAndStartExam(
            Exam exam,
            String roomNo,
            String seatNo,
            String examType,
            LocalDateTime startExam
    );

    List<SeatAssignment> findByExamAndExamType(Exam exam, String examType);
}


