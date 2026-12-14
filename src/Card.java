/**Card() - constructor with name and points
getName()
getPoints() **/
public class Card {
private String name;
private int points;

public Card(String name, int points)
{
	this.name = name;
	this.points = points;
}
public String getName()
{
	return name;
}
public int getPoints()
{
	return points;
}
}
