using System;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Insurance;

public class InsuranceContactDataPolicy
{
	private string _number;

	private string _numberExt;

	private string _policyNotes;

	private string _agentName;

	private string _coverageNotes;

	private string _underwritingCompany;

	public string Number
	{
		get
		{
			return _number;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("Number", text, 0, 25, isNullValid: true);
			_number = text;
		}
	}

	public string NumberExt
	{
		get
		{
			return _numberExt;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("NumberExt", text, 0, 3, isNullValid: true);
			_numberExt = text;
		}
	}

	public string PolicyNotes
	{
		get
		{
			return _policyNotes;
		}
		set
		{
			string policyNotes = value.SafeTruncate(4000);
			_policyNotes = policyNotes;
		}
	}

	public string CoverageCode { get; set; }

	public string CoverageNotes
	{
		get
		{
			return _coverageNotes;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("CoverageNotes", text, 0, 1000, isNullValid: true);
			_coverageNotes = text;
		}
	}

	public string AgentName
	{
		get
		{
			return _agentName;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("AgentName", text, 0, 70, isNullValid: true);
			_agentName = text;
		}
	}

	public string UnderwritingCompany
	{
		get
		{
			return _underwritingCompany;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("UnderwritingCompany", text, 0, 25, isNullValid: true);
			_underwritingCompany = text;
		}
	}

	public ContactPhone AgentPhone { get; set; }

	public string Adjuster { get; set; }

	public DateTime? ExpirationDate { get; set; }
}
