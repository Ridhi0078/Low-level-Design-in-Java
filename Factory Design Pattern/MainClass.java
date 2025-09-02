package FactoryPattern;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ShapeFactory shapefactoryObj=new ShapeFactory();
		Shape shapeObj=shapefactoryObj.getShape("CIRCLE");
		shapeObj.draw();
	}
}
