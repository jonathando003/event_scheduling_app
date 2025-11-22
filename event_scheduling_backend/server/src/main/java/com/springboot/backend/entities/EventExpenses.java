package com.springboot.backend.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.UUID;

@Entity
@Table(name = "event_expenses")
@Data
@EqualsAndHashCode(callSuper = false, of = {"id"})
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"}, ignoreUnknown = true)
public class EventExpenses extends MainEntity {

    @Id
    @Column(name = "event_expense_id")
    @GeneratedValue(generator = "system-uuid")
    private UUID id;

    @JoinColumn(name = "event_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Event event;

    @Column(name = "expense_name")
    private String expenseName;

    @Column(name = "expense_description")
    private String expenseDescription;

    @JoinColumn(name = "created_by")
    @ManyToOne(fetch = FetchType.LAZY)
    private Account createdBy;

    @Column(name = "expense_cost")
    private Double expenseCost;

    @Column(name = "currency_type")
    private String currencyType;

    @Column(name = "split_type")
    private String splitType;
}
