
package com.Tender.ServiceImplementation;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Tender.Dtos.TenderCreateDto;

import com.Tender.Dtos.UpdateTenderRequest;
import com.Tender.Entites.Tender;
import com.Tender.Entites.User;

import com.Tender.Entites.Enums.Status;

import com.Tender.Repository.TenderRepository;
import com.Tender.Repository.UserRepository;

import com.Tender.Service.TenderService;

import jakarta.transaction.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class TenderServiceImp implements TenderService {

    private final TenderRepository tenrepo;
    private final UserRepository userrepo;

    @Override
    public Tender createTender(TenderCreateDto req) {

        Tender t = new Tender(

                null, req.getTitle(),
                req.getDescription(),
                req.getDepartment(),
                req.getLocation(),
                req.getEstimatedCost(),
                req.getTenderFee(),
               
                req.getBidDeadline(),
                null, Status.DRAFT, null
        );

        return tenrepo.save(t);
    }

	@Override
	public List<Tender> findAll() {
		// TODO Auto-generated method stub
		return tenrepo.findAll();
	}

	@Override
	public Tender updateTender(Long id, UpdateTenderRequest req) {

	    int result = tenrepo.updateTender(
	            id,
	            req.getTitle(),
	            req.getDescription(),
	            req.getDepartment(),
	            req.getLocation(),
	            req.getEstimatedCost(),
	            req.getTenderFee(),
	            req.getBidDeadline(),
	            Status.DRAFT
	    );
	    if (result == 0) {
	        throw new RuntimeException("Tender not found or not in DRAFT status");
	    }

	    return tenrepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Tender not found"));
	}

	@Override
	public int updateTenderStatus(Long id, Status status) {
		// TODO Auto-generated method stub
		return tenrepo.updateTenderStatus(id, status);
	}

	@Override
	public void deleteById(Long id) {
		// TODO Auto-generated method stub
		tenrepo.deleteById(id);
	}
}
