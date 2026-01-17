package service;

import model.RekamMedis;
import java.util.ArrayList;
import java.util.List;

public class RekamMedisService {

    private static RekamMedisService instance;
    private List<RekamMedis> data = new ArrayList<>();

    private RekamMedisService(){}

    public static RekamMedisService getInstance(){
        if(instance == null) instance = new RekamMedisService();
        return instance;
    }

    public void simpan(RekamMedis rm){
        data.add(rm);
    }

    public List<RekamMedis> getAll(){
        return data;
    }
}
