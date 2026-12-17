using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.CommonType;

public sealed class State : LookupItem
{
	public static readonly State Alabama;

	public static readonly State Alaska;

	public static readonly State Arizona;

	public static readonly State Arkansas;

	public static readonly State California;

	public static readonly State Colorado;

	public static readonly State Connecticut;

	public static readonly State Delaware;

	public static readonly State Florida;

	public static readonly State Georgia;

	public static readonly State Hawaii;

	public static readonly State Idaho;

	public static readonly State Illinois;

	public static readonly State Indiana;

	public static readonly State Iowa;

	public static readonly State Kansas;

	public static readonly State Kentucky;

	public static readonly State Louisiana;

	public static readonly State Maine;

	public static readonly State Maryland;

	public static readonly State Massachusetts;

	public static readonly State Michigan;

	public static readonly State Minnesota;

	public static readonly State Mississippi;

	public static readonly State Missouri;

	public static readonly State Montana;

	public static readonly State Nebraska;

	public static readonly State Nevada;

	public static readonly State NewHampshire;

	public static readonly State NewJersey;

	public static readonly State NewMexico;

	public static readonly State NewYork;

	public static readonly State NorthCarolina;

	public static readonly State NorthDakota;

	public static readonly State Ohio;

	public static readonly State Oklahoma;

	public static readonly State Oregon;

	public static readonly State Pennsylvania;

	public static readonly State RhodeIsland;

	public static readonly State SouthCarolina;

	public static readonly State SouthDakota;

	public static readonly State Tennessee;

	public static readonly State Texas;

	public static readonly State Utah;

	public static readonly State Vermont;

	public static readonly State Virginia;

	public static readonly State Washington;

	public static readonly State WestVirginia;

	public static readonly State Wisconsin;

	public static readonly State Wyoming;

	public static readonly State AmericanSamoa;

	public static readonly State DistrictOfColumbia;

	public static readonly State FederatedStatesOfMicronesia;

	public static readonly State Guam;

	public static readonly State MarshallIslands;

	public static readonly State NorthernMarianaIslands;

	public static readonly State Palau;

	public static readonly State PuertoRico;

	public static readonly State VirginIslands;

	public static readonly List<State> States;

	private State(string code, string name)
	{
		Code = code;
		Name = name;
	}

	static State()
	{
		Alabama = new State("AL", "Alabama");
		Alaska = new State("AK", "Alaska");
		Arizona = new State("AZ", "Arizona");
		Arkansas = new State("AR", "Arkansas");
		California = new State("CA", "California");
		Colorado = new State("CO", "Colorado");
		Connecticut = new State("CT", "Connecticut");
		Delaware = new State("DE", "Delaware");
		Florida = new State("FL", "Florida");
		Georgia = new State("GA", "Georgia");
		Hawaii = new State("HI", "Hawaii");
		Idaho = new State("ID", "Idaho");
		Illinois = new State("IL", "Illinois");
		Indiana = new State("IN", "Indiana");
		Iowa = new State("IA", "Iowa");
		Kansas = new State("KS", "Kansas");
		Kentucky = new State("KY", "Kentucky");
		Louisiana = new State("LA", "Louisiana");
		Maine = new State("ME", "Maine");
		Maryland = new State("MD", "Maryland");
		Massachusetts = new State("MA", "Massachusetts");
		Michigan = new State("MI", "Michigan");
		Minnesota = new State("MN", "Minnesota");
		Mississippi = new State("MS", "Mississippi");
		Missouri = new State("MO", "Missouri");
		Montana = new State("MT", "Montana");
		Nebraska = new State("NE", "Nebraska");
		Nevada = new State("NV", "Nevada");
		NewHampshire = new State("NH", "New Hampshire");
		NewJersey = new State("NJ", "New Jersey");
		NewMexico = new State("NM", "New Mexico");
		NewYork = new State("NY", "New York");
		NorthCarolina = new State("NC", "North Carolina");
		NorthDakota = new State("ND", "North Dakota");
		Ohio = new State("OH", "Ohio");
		Oklahoma = new State("OK", "Oklahoma");
		Oregon = new State("OR", "Oregon");
		Pennsylvania = new State("PA", "Pennsylvania");
		RhodeIsland = new State("RI", "Rhode Island");
		SouthCarolina = new State("SC", "South Carolina");
		SouthDakota = new State("SD", "South Dakota");
		Tennessee = new State("TN", "Tennessee");
		Texas = new State("TX", "Texas");
		Utah = new State("UT", "Utah");
		Vermont = new State("VT", "Vermont");
		Virginia = new State("VA", "Virginia");
		Washington = new State("WA", "Washington");
		WestVirginia = new State("WV", "West Virginia");
		Wisconsin = new State("WI", "Wisconsin");
		Wyoming = new State("WY", "Wyoming");
		AmericanSamoa = new State("AS", "American Samoa");
		DistrictOfColumbia = new State("DC", "District of Columbia");
		FederatedStatesOfMicronesia = new State("FM", "Federated States of Micronesia");
		Guam = new State("GU", "Guam");
		MarshallIslands = new State("MH", "Marshall Islands");
		NorthernMarianaIslands = new State("MP", "Northern Mariana Islands");
		Palau = new State("PW", "Palau");
		PuertoRico = new State("PR", "Puerto Rico");
		VirginIslands = new State("VI", "Virgin Islands");
		States = new List<State>();
		States.Add(Alabama);
		States.Add(Alaska);
		States.Add(Arizona);
		States.Add(Arkansas);
		States.Add(California);
		States.Add(Colorado);
		States.Add(Connecticut);
		States.Add(Delaware);
		States.Add(Florida);
		States.Add(Georgia);
		States.Add(Hawaii);
		States.Add(Idaho);
		States.Add(Illinois);
		States.Add(Indiana);
		States.Add(Iowa);
		States.Add(Kansas);
		States.Add(Kentucky);
		States.Add(Louisiana);
		States.Add(Maine);
		States.Add(Maryland);
		States.Add(Massachusetts);
		States.Add(Michigan);
		States.Add(Minnesota);
		States.Add(Mississippi);
		States.Add(Missouri);
		States.Add(Montana);
		States.Add(Nebraska);
		States.Add(Nevada);
		States.Add(NewHampshire);
		States.Add(NewJersey);
		States.Add(NewMexico);
		States.Add(NewYork);
		States.Add(NorthCarolina);
		States.Add(NorthDakota);
		States.Add(Ohio);
		States.Add(Oklahoma);
		States.Add(Oregon);
		States.Add(Pennsylvania);
		States.Add(RhodeIsland);
		States.Add(SouthCarolina);
		States.Add(SouthDakota);
		States.Add(Tennessee);
		States.Add(Texas);
		States.Add(Utah);
		States.Add(Vermont);
		States.Add(Virginia);
		States.Add(Washington);
		States.Add(WestVirginia);
		States.Add(Wisconsin);
		States.Add(Wyoming);
		States.Add(AmericanSamoa);
		States.Add(DistrictOfColumbia);
		States.Add(FederatedStatesOfMicronesia);
		States.Add(Guam);
		States.Add(MarshallIslands);
		States.Add(NorthernMarianaIslands);
		States.Add(Palau);
		States.Add(PuertoRico);
		States.Add(VirginIslands);
	}
}
