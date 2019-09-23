package controllers.myModule;

import apimodels.Error;
import apimodels.Pet;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.FileInputStream;

public class PetsApiControllerImp implements PetsApiControllerImpInterface {
    @Override
    public void createPets()  {
        //Do your magic!!!
    }

    @Override
    public List<Pet> listPets(Integer limit)  {
        //Do your magic!!!
        return new ArrayList<Pet>();
    }

    @Override
    public Pet showPetById(String petId)  {
        //Do your magic!!!
        return new Pet();
    }

}
