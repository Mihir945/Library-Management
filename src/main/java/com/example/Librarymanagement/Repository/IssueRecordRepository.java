package com.example.Librarymanagement.Repository;

import com.example.Librarymanagement.Entity.IssueRecord;
import com.example.Librarymanagement.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IssueRecordRepository extends JpaRepository<IssueRecord, Long> {



}
