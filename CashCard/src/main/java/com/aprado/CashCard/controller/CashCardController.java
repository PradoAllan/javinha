package com.aprado.cashcard.controller;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.aprado.cashcard.CashCard;
import com.aprado.cashcard.CashCardApplication;
import com.aprado.cashcard.repository.CashCardRepository;

import java.security.Principal;

@RestController
@RequestMapping("/cashcards")
public class CashCardController {

    private final CashCardRepository cashCardRepository;

    private CashCardController(CashCardRepository cashCardRepository) {
        this.cashCardRepository = cashCardRepository;
    }

    @GetMapping("/{requestedId}")
    private ResponseEntity<CashCard> findById(@PathVariable Long requestedId, Principal principal) {
        Optional<CashCard> cashCardOptional = cashCardRepository.findByIdAndOwner(requestedId, principal.getName());

        if (cashCardOptional.isPresent()) {
            return ResponseEntity.ok(cashCardOptional.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    private ResponseEntity<List<CashCard>> findAll(Pageable pageable, Principal principal) {
        Page<CashCard> page = cashCardRepository.findByOwner(principal.getName(),
            PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                pageable.getSortOr(Sort.by(Sort.Direction.DESC, "amount")))
            );
        return ResponseEntity.ok(page.getContent());
    }


    @PostMapping
    private ResponseEntity<Void> createCashCard(@RequestBody CashCard newCashCardRequest, UriComponentsBuilder ucb, Principal principal) {
        CashCard cashCardWithOwner = new CashCard(null, newCashCardRequest.amount(), principal.getName());
        CashCard savedCashCard = cashCardRepository.save(cashCardWithOwner);

        URI locationOfNewCashCard = ucb.path("cashcards/{id}").buildAndExpand(savedCashCard.id()).toUri();

        return ResponseEntity.created(locationOfNewCashCard).build();
    }

    @PutMapping("/{requestedId}")
    private ResponseEntity<String> putCashCard(@PathVariable Long requestedId, @RequestBody CashCard cashCardUpdate, Principal principal) {
        Optional<CashCard> cashCard = cashCardRepository.findByIdAndOwner(requestedId, principal.getName());
        if (cashCard.isPresent()) {
            CashCard updatedCashCard = new CashCard(cashCard.get().id(), cashCardUpdate.amount(), principal.getName());
            cashCardRepository.save(updatedCashCard);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> deleteCashCard(@PathVariable Long id, Principal principal) {
        if (cashCardRepository.existsByIdAndOwner(id, principal.getName())) {
            cashCardRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // @PostMapping
    // private void createCashCard(@RequestBody CashCard cashCard) {
    //     System.out.println(cashCard.id());
    //     System.out.println(cashCard.amount());

    //     CashCard createdCashCard = cashCardRepository.save(cashCard);

    //     System.out.println(createdCashCard);
    // }


    // @GetMapping("/{requestedId}")
    // private ResponseEntity<CashCard> findById(@PathVariable Long requestedId) {
    //     ArrayList<CashCard> cashCardList = new ArrayList<CashCard>();
    //     cashCardList.add(new CashCard(99L, 123.45));
    //     cashCardList.add(new CashCard(100L, 1.2));
    //     cashCardList.add(new CashCard(101L, 2.0));
    //     cashCardList.add(new CashCard(102L, 42.42));
    //     cashCardList.add(new CashCard(103L, 10.42));
    //     cashCardList.add(new CashCard(104L, 12.45));
    //     cashCardList.add(new CashCard(105L, 145.00));
    //     cashCardList.add(new CashCard(106L, 1.23));

    //     for (CashCard cashCard : cashCardList) {
    //         if (cashCard.id().equals(requestedId))
    //             return ResponseEntity.ok(cashCard);
    //     }
    //     return ResponseEntity.notFound().build();
    // }

    // @GetMapping
    // private ResponseEntity<ArrayList<CashCard>> getAll() {
    //     ArrayList<CashCard> cashCardList = new ArrayList<CashCard>();
    //     cashCardList.add(new CashCard(99L, 123.45));
    //     cashCardList.add(new CashCard(100L, 1.2));
    //     cashCardList.add(new CashCard(101L, 2.0));
    //     cashCardList.add(new CashCard(102L, 42.42));
    //     cashCardList.add(new CashCard(103L, 10.42));
    //     cashCardList.add(new CashCard(104L, 12.45));
    //     cashCardList.add(new CashCard(105L, 145.00));
    //     cashCardList.add(new CashCard(106L, 1.23));

    //     return ResponseEntity.ok(cashCardList);
    // }
}