
package com.pixiepassport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.pixiepassport.model.Destination;

public interface DestinationRepository
        extends JpaRepository<Destination, Long> {
            Optional<Destination> findFirstByCityIgnoreCase(String city);

}
