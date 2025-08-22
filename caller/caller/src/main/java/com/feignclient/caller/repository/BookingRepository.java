package com.feignclient.caller.repository;


import com.feignclient.caller.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

}
////        } catch (FeignException.NotFound e) {
////            return Optional.empty(); // user not found
////        } catch (Exception e) {
////            throw new CustomException("Unexpected error while fetching user" );
////        }