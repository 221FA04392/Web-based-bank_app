import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import java.util.List;

public class TransactionDao {
    private SessionFactory sf;

    public TransactionDao(SessionFactory sf) {
        this.sf = sf;
    }

    // Save transaction
    public void save(TransactionRecord tr) {
        Session s = sf.openSession();
        Transaction tx = s.beginTransaction();
        s.save(tr);
        tx.commit();
        s.close();
    }

    // Find by id
    public TransactionRecord find(Long id) {
        Session s = sf.openSession();
        TransactionRecord tr = s.get(TransactionRecord.class, id);
        s.close();
        return tr;
    }

    // Recent transactions (without timestamp)
    public List<TransactionRecord> recentForAccount(Long accountId, int limit) {
        Session s = sf.openSession();
        List<TransactionRecord> list = s.createQuery(
            "from TransactionRecord t where t.account.id = :aid order by t.id desc",
            TransactionRecord.class
        )
        .setParameter("aid", accountId)
        .setMaxResults(limit)
        .list();
        s.close();
        return list;
    }
}
