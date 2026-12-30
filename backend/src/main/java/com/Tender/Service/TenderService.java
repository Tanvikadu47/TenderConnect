package com.Tender.Service;

import java.util.List;

import com.Tender.Dtos.TenderCreateDto;

import com.Tender.Dtos.UpdateTenderRequest;
import com.Tender.Entites.Tender;
import com.Tender.Entites.Enums.Status;

public interface TenderService {
	Tender createTender(TenderCreateDto req);
	List<Tender> findAll();
	Tender updateTender(Long id, UpdateTenderRequest req);
	int updateTenderStatus(Long id, Status status);
	 void deleteById(Long id);
}
