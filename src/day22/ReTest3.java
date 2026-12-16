package day22;

class ReTest3 {

    static class Animal {
        String sound() {
            return "Animal";
        }
    }

    static class Dog extends Animal {
        @Override
        String sound() {
            return "Woof";
        }
    }

    static class Box<T> {
        private T item;

        void set(T item) {
            this.item = item;
        }

        T get() {
            return item;
        }
    }

    public static void main(String[] args) {

        Box<Animal> animalBox = new Box<>();
        animalBox.set(new Dog());

        Box<Dog> dogBox = new Box<>();
        dogBox.set(new Dog());

        System.out.println(animalBox.get().sound());

        // TODO 1:
        // dogBox를 animalBox에 대입하는 코드를 작성
        // 컴파일 오류가 발생하면 주석 처리
        //animalBox.set(dogBox);
        
        // TODO 2:
        // animalBox.get()의 반환값을
        // Dog 변수에 저장하는 코드를 작성
        // 컴파일 오류가 발생하면 주석 처리
        // Dog dog = animalBox.get();
        
        // TODO 3:
        // animalBox.get()의 객체가 Dog인지
        // instanceof로 확인하고
        // Dog로 형변환하여 sound() 출력
        System.out.println(animalBox.get() instanceof Dog);
        Dog dog = (Dog)animalBox.get();
        System.out.println(dog.sound());
        
    }
    
    /*

	1. TODO 1~3을 구현해라. (3점)
	
	
	2. Dog extends Animal에서 어느 클래스가 부모이고 어느 클래스가 자식인지 설명해라. 
	Animal 부모 Dog가 자식
	
	3. animalBox.set(new Dog())는 가능한데 animalBox = dogBox는 불가능한 이유를 설명해라. 
	Animal과 Dog가 상속관계에 있다해서 Box<Animal>과 Box<Dog>가 상속관계이지 않다.
	
	4. animalBox.get()의 컴파일 시점 반환 타입과 실제 저장된 객체 타입을 각각 작성해라.
	animalBox 컴파일 시점 Animal 
	실제 저장된 객체 타입 Dog

     */
    
}