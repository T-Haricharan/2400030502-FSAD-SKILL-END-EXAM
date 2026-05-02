package com.klef.fsad.exam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentService 
{
	@Autowired
	private ShipmentRepository shipmentRepository;

	// POST
	public Shipment addShipment(Shipment shipment) 
	{
		return shipmentRepository.save(shipment);
	}

	// PUT
	public Shipment updateShipment(int id, Shipment shipment) 
	{
		Optional<Shipment> obj = shipmentRepository.findById(id);

		if(obj.isPresent()) 
		{
			Shipment s = obj.get();

			s.setName(shipment.getName());
			s.setDate(shipment.getDate());
			s.setStatus(shipment.getStatus());

			return shipmentRepository.save(s);
		}

		return null;
	}
}