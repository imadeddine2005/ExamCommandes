package ma.xproce.conferences.service;

import ma.xproce.conferences.dao.entities.Conferance;
import ma.xproce.conferences.dao.entities.Speaker;
import ma.xproce.conferences.dao.repositories.ConferanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConferanceManager implements IConferenceService {
    @Autowired
    private ConferanceRepository conferanceRepository;

    @Override
    public Conferance addConferance(Conferance conferance) {
        return conferanceRepository.save(conferance);
    }

    @Override
    public List<Conferance> getConferancesBySpeaker(Speaker speaker) {
        return conferanceRepository.findBySpeaker(speaker);
    }
}

