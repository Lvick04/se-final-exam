package animals.petstore.pet.types;
import animals.AnimalType;
import animals.petstore.pet.Pet;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.PetType;
import animals.petstore.pet.attributes.Skin;

import java.math.BigDecimal;

/**
 * Represents a bird that is in the pet store.
 */
public class Bird extends Pet implements PetImpl {

    private Breed breed;
    private int birdAge;

    public Bird(AnimalType animalType, Skin skinType,
                Gender gender, Breed breed) {
        this(animalType, skinType, gender, breed,
                BigDecimal.ZERO, 0);
    }

    public Bird(AnimalType animalType, Skin skinType,
                Gender gender, Breed breed, BigDecimal cost) {
        this(animalType, skinType, gender, breed, cost, 0);
    }

    public Bird(AnimalType animalType, Skin skinType,
                Gender gender, Breed breed,
                BigDecimal cost, int petStoreId) {

        super(PetType.BIRD, cost, gender, petStoreId);
        /**
         * Bird info
         */
        this.animalType = animalType;
        this.skinType = skinType;
        this.breed = breed;
        this.birdAge = 23;
    }

    @Override
    public Breed getBreed() {
        return breed;
    }

    public int getBirdAge() {
        return birdAge;
    }

    public AnimalType getAnimalType() {
        return animalType;
    }

    public String speak() {
        return "The bird goes " + getPetType().speak
                + "! " + getPetType().speak + "!";
    }
    public String birdHypoallergenic() {
        return petHypoallergenic(skinType)
                .replace("pet", "bird");
    }

    @Override
    public String toString() {
        return super.toString()
                + "The bird is " + animalType + "!\n"
                + "The bird breed is " + breed + "!\n"
                + birdHypoallergenic() + "\n"
                + speak() + "\n"
                + "This bird is about " + birdAge + " years old.";
    }
}
