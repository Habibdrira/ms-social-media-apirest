package tn.iteam.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.iteam.models.UserDetails;
@Repository
public interface UserRepository extends JpaRepository<UserDetails, Integer>
{

}
