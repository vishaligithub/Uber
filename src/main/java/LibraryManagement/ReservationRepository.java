package LibraryManagement;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ReservationRepository {

    private final Map<String, Set<Reservation>> reservationMap = new ConcurrentHashMap<>();
    private final Map<String, Deque<Reservation>> queue = new ConcurrentHashMap<>();

    public void addReservation(Reservation reservation){
        reservationMap.computeIfAbsent(reservation.getMemberId(),
                k -> new HashSet<>()).add(reservation);
        queue.computeIfAbsent(reservation.getIsbn(),
                k-> new ArrayDeque<>()).add(reservation);
    }

    public Set<Reservation> getReservationByMemberId(String memberID){
        return reservationMap.getOrDefault(memberID, null);
    }


    public Reservation pollHeadReservation(String isbn){
        if (queue.containsKey(isbn)){
            Reservation head = queue.get(isbn).poll();
            if (head!=null){
                reservationMap.getOrDefault(head.getMemberId(), new HashSet<>()).remove(head);
                return head;
            }
        }
        return null;
    }

    public void removeFromQueue(String isbn, String memberId){
        Optional<Reservation> first = reservationMap.getOrDefault(memberId, new HashSet<>()).stream()
                .filter(reservation -> reservation.getIsbn().equalsIgnoreCase(isbn))
                .findFirst();
        first.ifPresent(reservation -> reservationMap.getOrDefault(memberId, new HashSet<>()).remove(reservation));
        if (queue.containsKey(isbn)){
            queue.get(isbn).remove();
        }
    }

}
