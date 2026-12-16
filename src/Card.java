/**
public class Card()
* getName() - instantiates card with name and points
* getPoints() - returns point value of card
* getName() - returns name of card
**/
public class Card {
private String name;
private int points;

/**
* instantiates a card
* @param name, points
**/
public Card(String name, int points)
{
	this.name = name;
	this.points = points;
}

/**
* returns card name
* @return name
**/
public String getName()
{
	return name;
}

/**
* returns points
* @return points
**/
public int getPoints()
{
	return points;
}
}
