using System;
using System.CodeDom.Compiler;
using System.Collections;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Collections.Specialized;
using System.ComponentModel;
using System.Diagnostics;
using System.Diagnostics.Eventing;
using System.Diagnostics.Tracing;
using System.Globalization;
using System.IO;
using System.IO.Compression;
using System.Linq;
using System.Net;
using System.Net.NetworkInformation;
using System.Reflection;
using System.Runtime.CompilerServices;
using System.Runtime.InteropServices;
using System.Runtime.InteropServices.WindowsRuntime;
using System.Runtime.Serialization;
using System.Runtime.Serialization.Json;
using System.Runtime.Versioning;
using System.Security;
using System.Security.AccessControl;
using System.Security.Cryptography;
using System.Security.Cryptography.X509Certificates;
using System.Security.Permissions;
using System.Security.Principal;
using System.Text;
using System.Text.RegularExpressions;
using System.Threading;
using System.Threading.Tasks;
using System.Web;
using System.Windows;
using System.Windows.Automation.Peers;
using System.Windows.Automation.Provider;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Interop;
using System.Windows.Markup;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Shapes;
using Microsoft.CodeAnalysis;
using Microsoft.CommonSchema.Services.Logging;
using Microsoft.Diagnostics.Telemetry;
using Microsoft.Diagnostics.Telemetry.Internal;
using Microsoft.Management.Deployment;
using Microsoft.Marketplace.Storefront.Telemetry.Events;
using Microsoft.Marketplace.Storefront.Telemetry.LinkedEvents;
using Microsoft.Services.Store;
using Microsoft.UniversalStore.DisplayCatalog.Contracts.Version7.Ratings;
using Microsoft.Win32;
using StoreInstaller.Acquisition;
using StoreInstaller.Acquisition.PackageRetrieval;
using StoreInstaller.Helpers;
using StoreInstaller.Interop.Marshalling;
using StoreInstaller.Models;
using StoreInstaller.Resources;
using StoreInstaller.Telemetry;
using StoreInstaller.Telemetry.LinkedEvents;
using StoreInstaller.Theming;
using StoreInstaller.ViewModels;
using Windows.ApplicationModel;
using Windows.ApplicationModel.AppService;
using Windows.ApplicationModel.Core;
using Windows.ApplicationModel.Store.LicenseManagement;
using Windows.ApplicationModel.Store.Preview.InstallControl;
using Windows.Data.Json;
using Windows.Foundation;
using Windows.Foundation.Collections;
using Windows.Foundation.Metadata;
using Windows.Globalization;
using Windows.Management.Deployment;
using Windows.Services.Store;
using Windows.System;
using Windows.System.Profile;
using Windows.System.UserProfile;
using Windows.Web.Http;

[assembly: CompilationRelaxations(8)]
[assembly: RuntimeCompatibility(WrapNonExceptionThrows = true)]
[assembly: Debuggable(DebuggableAttribute.DebuggingModes.IgnoreSymbolStoreSequencePoints)]
[assembly: InternalsVisibleTo("StoreInstallerUnitTests")]
[assembly: DefaultDllImportSearchPaths(DllImportSearchPath.System32)]
[assembly: ThemeInfo(ResourceDictionaryLocation.None, ResourceDictionaryLocation.SourceAssembly)]
[assembly: TargetFramework(".NETFramework,Version=v4.7.2", FrameworkDisplayName = ".NET Framework 4.7.2")]
[assembly: AssemblyCompany("Microsoft Corporation")]
[assembly: AssemblyConfiguration("Release")]
[assembly: AssemblyCopyright("© Microsoft Corporation. All rights reserved.")]
[assembly: AssemblyFileVersion("22609.1501.4.0")]
[assembly: AssemblyInformationalVersion("22609.1501.4.0+2ee876db97d84a09e734c9def92bfc09c32ab513")]
[assembly: AssemblyProduct("Store Installer")]
[assembly: AssemblyTitle("Store Installer")]
[assembly: SecurityPermission(SecurityAction.RequestMinimum, SkipVerification = true)]
[assembly: AssemblyVersion("22609.1501.4.0")]
[module: UnverifiableCode]
[module: RefSafetyRules(11)]
namespace Microsoft.CodeAnalysis
{
	[CompilerGenerated]
	[Embedded]
	internal sealed class EmbeddedAttribute : Attribute
	{
	}
}
namespace System.Runtime.CompilerServices
{
	[CompilerGenerated]
	[Embedded]
	[AttributeUsage(AttributeTargets.Class | AttributeTargets.Property | AttributeTargets.Field | AttributeTargets.Event | AttributeTargets.Parameter | AttributeTargets.ReturnValue | AttributeTargets.GenericParameter, AllowMultiple = false, Inherited = false)]
	internal sealed class NullableAttribute : Attribute
	{
		public readonly byte[] NullableFlags;

		public NullableAttribute(byte P_0)
		{
			NullableFlags = new byte[1] { P_0 };
		}

		public NullableAttribute(byte[] P_0)
		{
			NullableFlags = P_0;
		}
	}
	[CompilerGenerated]
	[Embedded]
	[AttributeUsage(AttributeTargets.Class | AttributeTargets.Struct | AttributeTargets.Method | AttributeTargets.Interface | AttributeTargets.Delegate, AllowMultiple = false, Inherited = false)]
	internal sealed class NullableContextAttribute : Attribute
	{
		public readonly byte Flag;

		public NullableContextAttribute(byte P_0)
		{
			Flag = P_0;
		}
	}
	[CompilerGenerated]
	[Embedded]
	[AttributeUsage(AttributeTargets.Module, AllowMultiple = false, Inherited = false)]
	internal sealed class RefSafetyRulesAttribute : Attribute
	{
		public readonly int Version;

		public RefSafetyRulesAttribute(int P_0)
		{
			Version = P_0;
		}
	}
}
internal class ThisAssembly
{
	private class Git
	{
		public const bool IsDirty = false;
	}
}
namespace XamlGeneratedNamespace
{
	[DebuggerNonUserCode]
	[GeneratedCode("PresentationBuildTasks", "10.0.12.0")]
	[EditorBrowsable(EditorBrowsableState.Never)]
	public sealed class GeneratedInternalTypeHelper : InternalTypeHelper
	{
		protected override object CreateInstance(Type type, CultureInfo culture)
		{
			return Activator.CreateInstance(type, BindingFlags.Instance | BindingFlags.Public | BindingFlags.NonPublic | BindingFlags.CreateInstance, null, null, culture);
		}

		protected override object GetPropertyValue(PropertyInfo propertyInfo, object target, CultureInfo culture)
		{
			return propertyInfo.GetValue(target, BindingFlags.Default, null, null, culture);
		}

		protected override void SetPropertyValue(PropertyInfo propertyInfo, object target, object value, CultureInfo culture)
		{
			propertyInfo.SetValue(target, value, BindingFlags.Default, null, null, culture);
		}

		protected override Delegate CreateDelegate(Type delegateType, object target, string handler)
		{
			return (Delegate)target.GetType().InvokeMember("_CreateDelegate", BindingFlags.Instance | BindingFlags.NonPublic | BindingFlags.InvokeMethod, null, target, new object[2] { delegateType, handler }, null);
		}

		protected override void AddEventHandler(EventInfo eventInfo, object target, Delegate handler)
		{
			eventInfo.AddEventHandler(target, handler);
		}
	}
}
namespace Microsoft.Diagnostics.Telemetry
{
	internal class TelemetryEventSource : EventSource
	{
		public const EventKeywords Reserved44Keyword = (EventKeywords)17592186044416L;

		public const EventKeywords TelemetryKeyword = (EventKeywords)35184372088832L;

		public const EventKeywords MeasuresKeyword = (EventKeywords)70368744177664L;

		public const EventKeywords CriticalDataKeyword = (EventKeywords)140737488355328L;

		public const EventTags CostDeferredLatency = (EventTags)262144;

		public const EventTags CoreData = (EventTags)524288;

		public const EventTags InjectXToken = (EventTags)1048576;

		public const EventTags RealtimeLatency = (EventTags)2097152;

		public const EventTags NormalLatency = (EventTags)4194304;

		public const EventTags CriticalPersistence = (EventTags)8388608;

		public const EventTags NormalPersistence = (EventTags)16777216;

		public const EventTags DropPii = (EventTags)33554432;

		public const EventTags HashPii = (EventTags)67108864;

		public const EventTags MarkPii = (EventTags)134217728;

		public const EventFieldTags DropPiiField = (EventFieldTags)67108864;

		public const EventFieldTags HashPiiField = (EventFieldTags)134217728;

		private static readonly string[] MicrosoftTelemetryTraits = new string[2] { "ETW_GROUP", "{4f50731a-89cf-4782-b3e0-dce8c90476ba}" };

		private static readonly string[] WindowsCoreTelemetryTraits = new string[2] { "ETW_GROUP", "{c7de053a-0c2e-4a44-91a2-5222ec2ecdf1}" };

		private static readonly string[] MicrosoftPartnerTelemetryTraits = new string[2] { "ETW_GROUP", "{5ecb0bac-b930-47f5-a8a4-e8253529edb7}" };

		private static readonly string[][] TelemetryGroupTraitsMap = new string[3][] { MicrosoftTelemetryTraits, WindowsCoreTelemetryTraits, MicrosoftPartnerTelemetryTraits };

		public TelemetryEventSource(string eventSourceName)
			: base(eventSourceName, EventSourceSettings.EtwSelfDescribingEventFormat, MicrosoftTelemetryTraits)
		{
		}

		protected TelemetryEventSource()
			: base(EventSourceSettings.EtwSelfDescribingEventFormat, MicrosoftTelemetryTraits)
		{
		}

		protected TelemetryEventSource(TelemetryGroup telemetryGroup)
			: base(EventSourceSettings.EtwSelfDescribingEventFormat, TelemetryGroupTraitsMap[(int)telemetryGroup])
		{
		}

		public TelemetryEventSource(string eventSourceName, TelemetryGroup telemetryGroup)
			: base(eventSourceName, EventSourceSettings.EtwSelfDescribingEventFormat, TelemetryGroupTraitsMap[(int)telemetryGroup])
		{
		}

		public static EventSourceOptions TelemetryOptions()
		{
			return new EventSourceOptions
			{
				Keywords = (EventKeywords)35184372088832L
			};
		}

		public static EventSourceOptions MeasuresOptions()
		{
			return new EventSourceOptions
			{
				Keywords = (EventKeywords)70368744177664L
			};
		}
	}
	internal static class PrivTags
	{
		public const PartA_PrivTags BrowsingHistory = PartA_PrivTags.BrowsingHistory;

		public const PartA_PrivTags DeviceConnectivityAndConfiguration = PartA_PrivTags.DeviceConnectivityAndConfiguration;

		public const PartA_PrivTags InkingTypingAndSpeechUtterance = PartA_PrivTags.InkingTypingAndSpeechUtterance;

		public const PartA_PrivTags ProductAndServicePerformance = PartA_PrivTags.ProductAndServicePerformance;

		public const PartA_PrivTags ProductAndServiceUsage = PartA_PrivTags.ProductAndServiceUsage;

		public const PartA_PrivTags SoftwareSetupAndInventory = PartA_PrivTags.SoftwareSetupAndInventory;
	}
	internal static class PrivTagsAdvanced
	{
		public const PartA_PrivTags Account = PartA_PrivTags.Account;

		public const PartA_PrivTags CloudServiceProvider = PartA_PrivTags.CloudServiceProvider;

		public const PartA_PrivTags CommuteAndTravel = PartA_PrivTags.CommuteAndTravel;

		public const PartA_PrivTags CompensationAndBenefits = PartA_PrivTags.CompensationAndBenefits;

		public const PartA_PrivTags ContentConsumption = PartA_PrivTags.ContentConsumption;

		public const PartA_PrivTags Credentials = PartA_PrivTags.Credentials;

		public const PartA_PrivTags CustomerContact = PartA_PrivTags.CustomerContact;

		public const PartA_PrivTags CustomerContactList = PartA_PrivTags.CustomerContactList;

		public const PartA_PrivTags CustomerContent = PartA_PrivTags.CustomerContent;

		public const PartA_PrivTags DemographicInformation = PartA_PrivTags.DemographicInformation;

		public const PartA_PrivTags EnvironmentalSensor = PartA_PrivTags.EnvironmentalSensor;

		public const PartA_PrivTags EUII = PartA_PrivTags.EUII;

		public const PartA_PrivTags FeedbackAndRatings = PartA_PrivTags.FeedbackAndRatings;

		public const PartA_PrivTags FinancialAccountingAndRecords = PartA_PrivTags.FinancialAccountingAndRecords;

		public const PartA_PrivTags FitnessAndActivity = PartA_PrivTags.FitnessAndActivity;

		public const PartA_PrivTags InterestsAndFavorites = PartA_PrivTags.InterestsAndFavorites;

		public const PartA_PrivTags LearningAndDevelopment = PartA_PrivTags.LearningAndDevelopment;

		public const PartA_PrivTags LicensingAndPurchase = PartA_PrivTags.LicensingAndPurchase;

		public const PartA_PrivTags MicrosoftCommunications = PartA_PrivTags.MicrosoftCommunications;

		public const PartA_PrivTags PaymentInstrument = PartA_PrivTags.PaymentInstrument;

		public const PartA_PrivTags PreciseUserLocation = PartA_PrivTags.PreciseUserLocation;

		public const PartA_PrivTags ProfessionalAndPersonalProfile = PartA_PrivTags.ProfessionalAndPersonalProfile;

		public const PartA_PrivTags PublicPersonal = PartA_PrivTags.PublicPersonal;

		public const PartA_PrivTags Recruitment = PartA_PrivTags.Recruitment;

		public const PartA_PrivTags SearchRequestsAndQuery = PartA_PrivTags.SearchRequestsAndQuery;

		public const PartA_PrivTags Social = PartA_PrivTags.Social;

		public const PartA_PrivTags Support = PartA_PrivTags.Support;

		public const PartA_PrivTags SupportContent = PartA_PrivTags.SupportContent;

		public const PartA_PrivTags SupportInteraction = PartA_PrivTags.SupportInteraction;

		public const PartA_PrivTags WorkContracts = PartA_PrivTags.WorkContracts;

		public const PartA_PrivTags WorkplaceInteractions = PartA_PrivTags.WorkplaceInteractions;

		public const PartA_PrivTags WorkProfile = PartA_PrivTags.WorkProfile;

		public const PartA_PrivTags WorkRecognition = PartA_PrivTags.WorkRecognition;

		public const PartA_PrivTags WorkTime = PartA_PrivTags.WorkTime;
	}
	internal enum TelemetryGroup
	{
		MicrosoftTelemetry,
		WindowsCoreTelemetry,
		MicrosoftPartnerTelemetry
	}
}
namespace Microsoft.Diagnostics.Telemetry.Internal
{
	[Flags]
	internal enum PartA_PrivTags : ulong
	{
		None = 0uL,
		Account = 1uL,
		BrowsingHistory = 2uL,
		CloudServiceProvider = 4uL,
		CommuteAndTravel = 8uL,
		CompensationAndBenefits = 0x10uL,
		ContentConsumption = 0x20uL,
		Credentials = 0x40uL,
		CustomerContact = 0x80uL,
		CustomerContactList = 0x100uL,
		CustomerContent = 0x200uL,
		DemographicInformation = 0x400uL,
		DeviceConnectivityAndConfiguration = 0x800uL,
		EnvironmentalSensor = 0x1000uL,
		EUII = 0x2000uL,
		FeedbackAndRatings = 0x4000uL,
		FinancialAccountingAndRecords = 0x8000uL,
		FitnessAndActivity = 0x10000uL,
		InkingTypingAndSpeechUtterance = 0x20000uL,
		InterestsAndFavorites = 0x40000uL,
		LearningAndDevelopment = 0x80000uL,
		LicensingAndPurchase = 0x100000uL,
		MicrosoftCommunications = 0x200000uL,
		PaymentInstrument = 0x400000uL,
		PreciseUserLocation = 0x800000uL,
		ProductAndServicePerformance = 0x1000000uL,
		ProductAndServiceUsage = 0x2000000uL,
		ProfessionalAndPersonalProfile = 0x4000000uL,
		PublicPersonal = 0x8000000uL,
		Recruitment = 0x10000000uL,
		SearchRequestsAndQuery = 0x20000000uL,
		Social = 0x40000000uL,
		SoftwareSetupAndInventory = 0x80000000uL,
		Support = 0x100000000uL,
		SupportContent = 0x200000000uL,
		SupportInteraction = 0x400000000uL,
		WorkContracts = 0x800000000uL,
		WorkplaceInteractions = 0x1000000000uL,
		WorkProfile = 0x2000000000uL,
		WorkRecognition = 0x4000000000uL,
		WorkTime = 0x8000000000uL
	}
}
namespace Microsoft.Marketplace.Storefront.Telemetry.Events
{
	public enum PageActionBehavior
	{
		Undefined = 0,
		Other = -1,
		NavigationBack = -2,
		Navigation = -3,
		PageScroll = -4,
		Search = -5,
		Purchase = -6,
		SignInUser = -7,
		SignOutUser = -8,
		ReadMore = -9,
		ReadLess = -10,
		Vote = -11,
		SeeFlyout = -12,
		ReportReview = -13,
		ClosePopup = -14,
		Refresh = -15,
		UpdateReview = -16,
		Install = -17,
		Update = -18,
		RequiredStoreUpdate = -19,
		ReportReviewResponse = -20,
		PauseDownload = -21,
		ResumeDownload = -22,
		RetryDownload = -23,
		CancelDownload = -24,
		OSProProductLinkClick = -25,
		OSStartUpgrade = -26,
		OSPurchaseWithCode = -27,
		OSRetry = -28,
		OSUpgradeConfirm = -29,
		ToggleControl = -30,
		SubmitReview = -31,
		Open = -32,
		WindowSizeChanged = -33,
		InstallTrial = -34,
		OpenTrial = -35,
		StarRatingSelected = -36,
		PlayVideo = -37,
		NavigateToVideoDeeplink = -38,
		ShareApp = -39,
		InstallVolumeChanged = -42,
		InstallVolumeSelected = -43,
		MoveToFrontOfDownloadQueue = -44,
		InstallControlErrorRemediation = -45,
		InstallControlNavigateToDownloadQueue = -46,
		InstallControlReadyLaunchProduct = -47,
		PurchaseOptionsChanged = -48,
		FilterOptionChanged = -49,
		CancelTokenRedemption = -50,
		SplitViewPaneChanged = -51,
		EnterCodeTokenRedemption = -52,
		Play = -53,
		DownloadMovieOrTv = -54,
		Deeplink = -55,
		ProvisionAccount = -56,
		DownloadAlbum = -57,
		DownloadSong = -58,
		RentalStreamClicked = -59,
		RentalDownloadClicked = -60,
		IsRentalStreaming = -61,
		IsRentalDownload = -62,
		RentalDialogCanceled = -63,
		FilterExpansionToggled = -64,
		ReviewStore = -65,
		BackgroundVideoStopped = -66,
		CheckForUpdatesClick = -67,
		SearchSubmitted = -68,
		GetOfferFromMyLibrary = -69,
		Pin = -70,
		[Obsolete("Push to install is no longer supported.")]
		PushToInstallFromMyLibrary = -71,
		EditionSelectorOpened = -72,
		TabSelectionChanged = -73,
		DepartmentFlyoutOpened = -74,
		AllDepartmentsButtonClicked = -75,
		MyLibraryAllOwnedSelected = -76,
		MyLibraryInstalledOnThisDeviceSelected = -77,
		MyLibraryReadyToInstallSelected = -78,
		MyLibraryDownloadsAndUpdatesSelected = -79,
		MyLibraryWorkAppsSelected = -80,
		MyLibraryOemOffersSelected = -81,
		NavigationMoreButtonClicked = -82,
		MyLibraryPinMyLibraryToStartButtonClicked = -83,
		MyLibraryUnpinMyLibraryFromStartButtonClicked = -84,
		DepartmentFlyoutItemClicked = -85,
		MyLibraryXboxGamePassSelected = -86,
		MyLibraryXboxGoldLiveSelected = -87,
		MyLibraryEAAccessSelected = -88,
		MyLibraryBundlePageSelected = -89,
		MyLibrarySubscriptionPageSelected = MyLibraryBundlePageSelected,
		ColorPickerColorHover = -90,
		MyLibraryDigitalAttachSelected = -91,
		DigitalAttachRedeemAction = -92,
		DigitalAttachMoreInfoPopupAction = -93,
		DigitalAttachPageRefreshAction = -94,
		CheckBox = -95,
		RedirectDialogGetButtonClicked = -96,
		LifelineUpdateStarted = -97,
		LifelineUpdateFailed = -98,
		LifelineUpdateLaunchLegacy = -100,
		LifelineLearnMore = -101,
		SpotlightAction = -105,
		FilterPaneToggled = -106,
		AutoSuggestionSelected = -108,
		ProductPrivacyPolicyClicked = -109,
		RedirectDialogLaunchButtonClicked = -110,
		RedirectDialogHideButtonClicked = -112,
		InstallResult = -111,
		SidecarTest = -113,
		EditorialProductClicked = -114,
		EditorialStoryRefreshed = -115,
		ExternalStreaming = -116,
		MiniPdpRequested = -117,
		MiniPdpRedirected = -118,
		WsaFirstRunExperience = -119,
		RestoreAll = -120,
		AutoPlay = -121,
		PopupCardOpen = -122,
		PopupCardClose = -123,
		PopupCardMuteOn = -124,
		PopupCardMuteOff = -125,
		PopupCardOpenPDP = -126,
		RestoreDialogActionURI = -127,
		Repair = -128,
		InstallDependency = -129,
		PartnerReferral = 220,
		WindowClose = -130,
		PlayNow = -131,
		GameInstallDialogConfirmed = -132,
		GamingServicesDefaultDriveChanged = -133,
		GamingServicesDefaultFolderChanged = -134,
		GamingServicesDriveSelected = -135,
		WindowAutoClose = -136,
		DeviceUnlinkDialogPrimaryButtonClicked = -137,
		DeviceUnlinkDialogCloseButtonClicked = -138,
		DeviceUnlinkDialogUnlinkButtonClicked = -139
	}
}
namespace Microsoft.Marketplace.Storefront.Telemetry.LinkedEvents
{
	internal enum ButtonType : byte
	{
		Unknown,
		Get,
		Buy,
		Trial,
		Install,
		SeeAll,
		Gift,
		Open,
		Redeem,
		Repair,
		Share,
		Upsell,
		Preview,
		GameHub,
		ManageSubscription,
		Library,
		Settings,
		Profile,
		Back,
		SignIn,
		SignOut,
		NavItem,
		WindowClose,
		OpenFlyout,
		SearchByTarget,
		CollectionNavItem,
		ExternalLink,
		UpdateOS,
		PlayNow,
		SecondaryBuy,
		SeeBundles,
		Update,
		MoreInfo,
		PauseDownload,
		ResumeDownload,
		CancelDownload,
		RetryDownload,
		RedirectDialog,
		Watch,
		Installed,
		OpenEditorial,
		Refresh,
		Next,
		ManageGame
	}
	public enum CompletionType : byte
	{
		Succeeded = 1,
		Failed,
		Canceled
	}
	[EventData]
	public sealed class ErrorInfo
	{
		public string type { get; set; }

		public int hr { get; set; }

		public string msg { get; set; }

		public static ErrorInfo FromException(Exception ex)
		{
			return new ErrorInfo
			{
				type = ex.GetType().Name,
				hr = ex.HResult,
				msg = ex.Message
			};
		}

		public static ErrorInfo FromMessage(string message)
		{
			return new ErrorInfo
			{
				hr = -2146233088,
				msg = message,
				type = "System.Exception"
			};
		}
	}
	internal enum PageType : byte
	{
		UnknownPage = 0,
		DepartmentPage = 1,
		FilteredCollectionPage = 2,
		CuratedCollectionPage = 3,
		DiscoveryCollectionPage = 4,
		DiscoveryProductPlacementCollectionPage = 5,
		PublisherCollectionPage = 6,
		RelatedProductsCollectionPage = 7,
		AddOnsCollectionPage = 8,
		CollectionListPage = 9,
		SearchPage = 10,
		SearchByExtensionPage = 11,
		SearchByProtocolPage = 12,
		SearchByTagsPage = 13,
		ProductPage = 14,
		SubscriptionDetailsPage = 15,
		LibraryPage = 16,
		SettingsPage = 17,
		UnavailablePage = 18,
		MiniPDP = 19,
		InstantGaming = 20,
		DownloadsPage = 21,
		StoreInstaller = 22,
		TestPage = byte.MaxValue
	}
	[EventData]
	internal sealed class PartAExt_app
	{
		public string expId { get; set; }

		public string userId { get; set; }

		public string ver { get; set; }
	}
	public enum PurchaseExperienceProvider : byte
	{
		Unknown,
		Ember,
		ReactBuyNow,
		MicrosoftWallet
	}
	public enum PurchaseType : byte
	{
		Free = 1,
		Paid,
		Gift,
		Redeem
	}
	internal interface ILinkedEvent
	{
		LinkedEventType type { get; }

		int ver { get; }

		PartAExt_app PartAExt_app { get; }

		string __TlgCV__ { get; }

		PartA_PrivTags PartA_PrivTags { get; }

		int seq { get; }

		int pSeq { get; }
	}
	internal interface ILinkedEvent<out TData> : ILinkedEvent where TData : LinkedEventData
	{
		TData data { get; }
	}
	internal interface ILinkedEvent<out TData, out TMetadata> : ILinkedEvent<TData>, ILinkedEvent where TData : LinkedEventData where TMetadata : LinkedEventContextContainer
	{
		TMetadata metadata { get; }
	}
	internal sealed class LinkedEventCommonInfo
	{
		public LinkedEvent Parent { get; set; }

		public PartAExt_app ApplicationInfo { get; set; }

		public string CorrelationVector { get; set; }

		public int SequenceNumber { get; set; }

		public int ParentSequenceNumber { get; set; }
	}
	internal static class LinkedEventConstants
	{
		public const string AsimovEventName = "LinkedEvent";

		public const string SchemaVersionFieldName = "ver";

		public const string TypeFieldName = "type";
	}
	internal abstract class LinkedEventContextContainer
	{
		[EventData]
		public sealed class GeneralContext : LinkedEventContextContainer
		{
		}

		[EventData]
		public sealed class ProductAndPageContext : LinkedEventContextContainer
		{
			public LinkedEventContext.PageV2 Page { get; set; }

			public LinkedEventContext.ProductV1 Product { get; set; }
		}

		[EventData]
		public sealed class ProductAndPageAndContentContext : LinkedEventContextContainer
		{
			public LinkedEventContext.PageV2 Page { get; set; }

			public LinkedEventContext.ProductV1 Product { get; set; }

			public LinkedEventContext.ContentV2 Content { get; set; }
		}

		[EventData]
		public sealed class ProductAndPageAndContentAndPurchaseContext : LinkedEventContextContainer
		{
			public LinkedEventContext.PageV2 Page { get; set; }

			public LinkedEventContext.ProductV1 Product { get; set; }

			public LinkedEventContext.ContentV2 Content { get; set; }

			public LinkedEventContext.PurchaseV2 Purchase { get; set; }
		}

		public LinkedEventContext.GeneralV5 General { get; set; }
	}
	internal abstract class LinkedEventContext
	{
		[EventData]
		public sealed class ContentV2 : LinkedEventContext
		{
			public override int ver => 2;

			public string contentId { get; set; }

			public string contentType { get; set; }

			public string contentName { get; set; }

			public string contentSource { get; set; }

			public int slot { get; set; }
		}

		[EventData]
		public sealed class GeneralV5 : LinkedEventContext
		{
			public override int ver => 5;

			public string cid { get; set; }

			public string ocid { get; set; }

			public string src { get; set; }

			public string callerPfn { get; set; }

			public string locale { get; set; }

			public string region { get; set; }

			public string muid { get; set; }

			public string flights { get; set; }

			public string assignmentContext { get; set; }

			public string tasGuid { get; set; }

			public int seq { get; set; }

			public string webId { get; set; }

			public string webSessionId { get; set; }
		}

		[EventData]
		public sealed class PageV2 : LinkedEventContext
		{
			public override int ver => 2;

			public PageType type { get; set; }

			public string id { get; set; }

			public string uri { get; set; }

			public string tags { get; set; }

			public Guid imp { get; set; }

			public int seq { get; set; }
		}

		[EventData]
		public sealed class ProductV1 : LinkedEventContext
		{
			public override int ver => 1;

			public string pId { get; set; }
		}

		[EventData]
		public sealed class PurchaseV2 : LinkedEventContext
		{
			public override int ver => 2;

			public PurchaseType type { get; set; }

			public string skuId { get; set; }

			public string availabilityId { get; set; }

			public double price { get; set; }
		}

		public abstract int ver { get; }
	}
	internal abstract class LinkedEvent : ILinkedEvent
	{
		public PartAExt_app PartAExt_app { get; set; }

		public string __TlgCV__ { get; set; }

		public PartA_PrivTags PartA_PrivTags { get; } = PartA_PrivTags.ProductAndServiceUsage;

		public int seq { get; set; }

		public int pSeq { get; set; }

		public abstract int ver { get; }

		public abstract LinkedEventType type { get; }
	}
	internal abstract class LinkedEvent<TData> : LinkedEvent, ILinkedEvent<TData>, ILinkedEvent where TData : LinkedEventData
	{
		public TData data { get; set; }

		public sealed override int ver => data.Version;

		public sealed override LinkedEventType type => data.EventType;
	}
	[EventData]
	internal sealed class LinkedEvent<TData, TMetadata> : LinkedEvent<TData>, ILinkedEvent<TData, TMetadata>, ILinkedEvent<TData>, ILinkedEvent where TData : LinkedEventData where TMetadata : LinkedEventContextContainer
	{
		public TMetadata metadata { get; set; }
	}
	internal abstract class LinkedEventData
	{
		public abstract class ActionFailedBase : LinkedEventData
		{
			public ErrorInfo err { get; set; }
		}

		[EventData]
		public sealed class ButtonClickedV1 : LinkedEventData
		{
			[EventIgnore]
			public override LinkedEventType EventType => LinkedEventType.ButtonClicked;

			[EventIgnore]
			public override int Version => 1;
		}

		[EventData]
		public sealed class ButtonShownV2 : ContentShownBase
		{
			[EventIgnore]
			public override LinkedEventType EventType => LinkedEventType.ButtonShown;

			[EventIgnore]
			public override int Version => 2;

			public ButtonType type { get; set; }
		}

		public abstract class ContentShownBase : LinkedEventData
		{
			public string contentId { get; set; }

			public string contentType { get; set; }

			public string contentName { get; set; }

			public string contentSource { get; set; }

			public int slot { get; set; }
		}

		[EventData]
		public sealed class ContentShownV1 : ContentShownBase
		{
			[EventIgnore]
			public override LinkedEventType EventType => LinkedEventType.ContentShown;

			[EventIgnore]
			public override int Version => 1;
		}

		[EventData]
		public sealed class InstallCompletedV1 : LinkedEventData
		{
			[EventIgnore]
			public override LinkedEventType EventType => LinkedEventType.InstallCompleted;

			[EventIgnore]
			public override int Version => 1;

			public CompletionType result { get; set; }
		}

		[EventData]
		public sealed class InstallFailedV2 : ActionFailedBase
		{
			[EventIgnore]
			public override LinkedEventType EventType => LinkedEventType.InstallFailed;

			[EventIgnore]
			public override int Version => 2;

			public CompletionType result { get; set; }
		}

		[EventData]
		public sealed class InstallStartedV1 : LinkedEventData
		{
			[EventIgnore]
			public override LinkedEventType EventType => LinkedEventType.InstallStarted;

			[EventIgnore]
			public override int Version => 1;
		}

		[EventData]
		public sealed class PageShownV2 : LinkedEventData
		{
			[EventIgnore]
			public override LinkedEventType EventType => LinkedEventType.PageShown;

			[EventIgnore]
			public override int Version => 2;

			public PageType type { get; set; }

			public string id { get; set; }

			public string uri { get; set; }

			public string tags { get; set; }

			public Guid imp { get; set; }
		}

		[EventData]
		public sealed class PurchaseCompletedV3 : LinkedEventData
		{
			[EventIgnore]
			public override LinkedEventType EventType => LinkedEventType.PurchaseCompleted;

			[EventIgnore]
			public override int Version => 3;

			public CompletionType result { get; set; }

			public string orderId { get; set; }

			public string paymentFamily { get; set; }

			public string paymentType { get; set; }

			public bool rewardsUsed { get; set; }

			public bool giftCardUsed { get; set; }

			public PurchaseExperienceProvider provider { get; set; }
		}

		[EventData]
		public sealed class PurchaseFailedV3 : ActionFailedBase
		{
			[EventIgnore]
			public override LinkedEventType EventType => LinkedEventType.PurchaseFailed;

			[EventIgnore]
			public override int Version => 3;

			public CompletionType result { get; set; }

			public string orderId { get; set; }
		}

		[EventData]
		public sealed class PurchaseStartedV4 : LinkedEventData
		{
			[EventIgnore]
			public override LinkedEventType EventType => LinkedEventType.PurchaseStarted;

			[EventIgnore]
			public override int Version => 4;

			public PurchaseType type { get; set; }

			public string skuId { get; set; }

			public string availabilityId { get; set; }

			public double price { get; set; }

			public PurchaseExperienceProvider provider { get; set; }
		}

		public abstract LinkedEventType EventType { get; }

		public abstract int Version { get; }
	}
	internal enum LinkedEventType : ushort
	{
		Debug,
		ClientLaunched,
		[Obsolete("Removed in PR #9340820.", true)]
		NavigationChromeShown,
		PageShown,
		SpotlightItemShown,
		SpotlightItemViewModeChanged,
		CollectionShown,
		ProductCardShown,
		[Obsolete("Removed in PR #9340820.", true)]
		Navigated,
		[Obsolete("Use ButtonShown instead.", true)]
		ActionButtonShown,
		[Obsolete("Use ButtonClicked instead.", true)]
		ActionButtonClicked,
		DownloadStarted,
		DownloadPaused,
		DownloadResumed,
		DownloadCompleted,
		DownloadFailed,
		InstallStarted,
		InstallCompleted,
		InstallFailed,
		PurchaseStarted,
		PurchaseCompleted,
		PurchaseFailed,
		[Obsolete("Removed in PR #10257521.", true)]
		WindowSizeChanged,
		ButtonShown,
		ButtonClicked,
		ContentShown,
		ContentFailed,
		ProtocolActivated,
		FilterSelected,
		SearchQueryChanged,
		SearchSuggestionShown,
		SearchQuerySubmitted,
		PopupCardShown,
		ActionSucceeded,
		ActionFailed,
		BackgroundTaskLaunched,
		BackgroundTaskCanceled,
		BackgroundTaskSucceeded,
		BackgroundTaskFailed,
		PurchaseAuthenticationCompleted,
		PurchaseAddPaymentInstrumentStarted,
		PurchaseAddPaymentInstrumentCompleted,
		PurchaseDialogShown,
		PurchaseFlowErrorShown,
		PurchaseCheckoutStarted
	}
}
namespace Microsoft.CommonSchema.Services.Logging
{
	[Serializable]
	[EventData(Name = "__TlgCV__")]
	internal class CorrelationVector
	{
		public enum CorrelationVectorVersion
		{
			Version1,
			Version2
		}

		private readonly string correlationVectorBase;

		private int lastExtension;

		private readonly CorrelationVectorVersion version;

		private const byte MaxVectorLength = 63;

		private const byte MaxVectorLengthV2 = 127;

		private const byte VectorBaseLength = 16;

		private const byte VectorBaseLengthV2 = 22;

		private static bool validateCorrelationVectorDuringCreation;

		public const string HeaderName = "MS-CV";

		public const string Key = "MS-CorrelationVector";

		public static bool ValidateCorrelationVectorDuringCreation
		{
			get
			{
				return validateCorrelationVectorDuringCreation;
			}
			set
			{
				validateCorrelationVectorDuringCreation = value;
			}
		}

		public string Value => correlationVectorBase + "." + lastExtension;

		public string Base => correlationVectorBase;

		public static CorrelationVector Set(string correlationVector)
		{
			CorrelationVectorVersion correlationVectorVersion = InferVersion(correlationVector);
			if (validateCorrelationVectorDuringCreation)
			{
				ValidateCorrelationVector(correlationVector, correlationVectorVersion);
			}
			int num = correlationVector.LastIndexOf('.');
			int num2 = int.Parse(correlationVector.Substring(num + 1));
			return new CorrelationVector(correlationVector.Remove(num), num2, correlationVectorVersion);
		}

		public static CorrelationVector Extend(string correlationVector)
		{
			CorrelationVectorVersion correlationVectorVersion = InferVersion(correlationVector);
			if (ValidateCorrelationVectorDuringCreation)
			{
				ValidateCorrelationVector(correlationVector, correlationVectorVersion);
			}
			return new CorrelationVector(correlationVector, 0, correlationVectorVersion);
		}

		private static CorrelationVectorVersion InferVersion(string correlationVector)
		{
			int num = correlationVector.IndexOf('.');
			if (16 == num)
			{
				return CorrelationVectorVersion.Version1;
			}
			if (22 == num)
			{
				return CorrelationVectorVersion.Version2;
			}
			throw new ArgumentException(string.Format(CultureInfo.CurrentCulture, "Invalid correlation vector {0}", correlationVector));
		}

		public CorrelationVector()
			: this(CorrelationVectorVersion.Version1)
		{
		}

		public CorrelationVector(CorrelationVectorVersion version)
		{
			this.version = version;
			lastExtension = 0;
			correlationVectorBase = GetUniqueValue();
		}

		public CorrelationVector(Guid vectorBase)
		{
			version = CorrelationVectorVersion.Version2;
			lastExtension = 0;
			correlationVectorBase = Convert.ToBase64String(vectorBase.ToByteArray()).Substring(0, 22);
		}

		private CorrelationVector(string vectorBase, int lastExtension)
			: this(vectorBase, lastExtension, CorrelationVectorVersion.Version1)
		{
		}

		private CorrelationVector(string vectorBase, int lastExtension, CorrelationVectorVersion version)
		{
			this.version = version;
			correlationVectorBase = vectorBase;
			this.lastExtension = lastExtension;
		}

		public string Increment()
		{
			if (!CanIncrement())
			{
				return Value;
			}
			int num = Interlocked.Increment(ref lastExtension);
			return correlationVectorBase + "." + num;
		}

		public override string ToString()
		{
			return Value;
		}

		public bool Equals(CorrelationVector vector)
		{
			if (vector == null)
			{
				return false;
			}
			return Value == vector.Value;
		}

		private static void ValidateCorrelationVector(string correlationVector, CorrelationVectorVersion version)
		{
			if (version == CorrelationVectorVersion.Version1)
			{
				ValidateCorrelationVector(correlationVector, 63, 16);
				return;
			}
			if (CorrelationVectorVersion.Version2 == version)
			{
				ValidateCorrelationVector(correlationVector, 127, 22);
				return;
			}
			throw new ArgumentException(string.Format(CultureInfo.CurrentCulture, "Unsupported correlation vector version: {0}", version));
		}

		private static void ValidateCorrelationVector(string correlationVector, byte maxVectorLength, byte baseLength)
		{
			if (string.IsNullOrWhiteSpace(correlationVector) || correlationVector.Length > maxVectorLength)
			{
				throw new ArgumentException(string.Format(CultureInfo.CurrentCulture, "The Correlation vector can not be null or bigger than {0} characters", maxVectorLength));
			}
			string[] array = correlationVector.Split('.');
			if (array.Length < 2 || array[0].Length != baseLength)
			{
				throw new ArgumentException(string.Format(CultureInfo.CurrentCulture, "Invalid correlation vector {0}", correlationVector));
			}
			for (int i = 1; i < array.Length; i++)
			{
				if (!int.TryParse(array[i], out var _))
				{
					throw new ArgumentException(string.Format(CultureInfo.CurrentCulture, "Invalid correlation vector {0}. Invalid Int32 value {1}", correlationVector, array[i]));
				}
			}
		}

		private string GetUniqueValue()
		{
			byte[] inArray = Guid.NewGuid().ToByteArray();
			if (version == CorrelationVectorVersion.Version1)
			{
				return Convert.ToBase64String(inArray, 0, 12);
			}
			if (CorrelationVectorVersion.Version2 == version)
			{
				return Convert.ToBase64String(inArray).Substring(0, 22);
			}
			throw new InvalidOperationException(string.Format(CultureInfo.CurrentCulture, "Unsupported correlation vector version: {0}", version));
		}

		private bool CanIncrement()
		{
			int num = lastExtension + 1;
			double num2 = (double)correlationVectorBase.Length + Math.Floor(Math.Log10(num) + 1.0) + 1.0;
			byte b;
			if (version == CorrelationVectorVersion.Version1)
			{
				b = 63;
			}
			else
			{
				if (CorrelationVectorVersion.Version2 != version)
				{
					throw new InvalidOperationException(string.Format(CultureInfo.CurrentCulture, "Unsupported correlation vector version: {0}", version));
				}
				b = 127;
			}
			if (!(num2 <= (double)(int)b))
			{
				return lastExtension > int.MaxValue;
			}
			return true;
		}
	}
}
namespace Microsoft.UniversalStore.DisplayCatalog.Contracts.Version7.Ratings
{
	[DataContract]
	public class Rating
	{
		[DataMember]
		public int Age { get; set; }

		[DataMember]
		public IList<RatingAlternateId> AlternateIds { get; set; }

		[DataMember]
		public bool IsExpired { get; set; }

		[DataMember]
		public IList<RatingLocalizedProperties> LocalizedProperties { get; set; }

		[DataMember]
		public IList<RatingMarketProperties> MarketProperties { get; set; }

		[DataMember]
		public string Name { get; set; }
	}
	[DataContract]
	public class RatingAlternateId
	{
		[DataMember]
		public string IdType { get; set; }

		[DataMember]
		public string Value { get; set; }
	}
	[DataContract]
	public class RatingBoard
	{
		[DataMember]
		public IList<RatingBoardAlternateId> AlternateIds { get; set; }

		[DataMember]
		public IList<string> DefaultForDomains { get; set; }

		[DataMember]
		public IList<string> Domains { get; set; }

		[DataMember]
		public IList<RatingBoardLocalizedProperties> LocalizedProperties { get; set; }

		[DataMember]
		public IList<RatingBoardMarketProperties> MarketProperties { get; set; }

		[DataMember]
		public string Name { get; set; }

		[DataMember]
		public Dictionary<string, Rating> Ratings { get; set; }
	}
	[DataContract]
	public class RatingBoardAlternateId
	{
		[DataMember]
		public string IdType { get; set; }

		[DataMember]
		public string Value { get; set; }
	}
	[DataContract]
	public class RatingBoardDescriptor
	{
		[DataMember]
		public string Descriptor { get; set; }

		[DataMember]
		public string Key { get; set; }

		[DataMember]
		public string LogoUrl { get; set; }
	}
	[DataContract]
	public class RatingBoardDisclaimer
	{
		[DataMember]
		public string Disclaimer { get; set; }

		[DataMember]
		public string Key { get; set; }

		[DataMember]
		public string LogoUrl { get; set; }
	}
	[DataContract]
	public class RatingBoardInteractiveElement
	{
		[DataMember]
		public string InteractiveElement { get; set; }

		[DataMember]
		public string Key { get; set; }

		[DataMember]
		public string LogoUrl { get; set; }
	}
	[DataContract]
	public class RatingBoardLocalizedProperties
	{
		[DataMember]
		public IList<RatingBoardDescriptor> Descriptors { get; set; }

		[DataMember]
		public IList<RatingBoardDisclaimer> Disclaimers { get; set; }

		[DataMember]
		public IList<RatingBoardInteractiveElement> InteractiveElements { get; set; }

		[DataMember]
		public string Language { get; set; }

		[DataMember]
		public string LongName { get; set; }

		[DataMember]
		public string ShortName { get; set; }

		[DataMember]
		public Uri Url { get; set; }
	}
	[DataContract]
	public class RatingBoardMarketProperties
	{
		[DataMember]
		public string Market { get; set; }

		[DataMember]
		public int Priority { get; set; }

		[DataMember]
		public IDictionary<string, int> DomainPriority { get; set; }
	}
	[DataContract]
	public class RatingLocalizedProperties
	{
		[DataMember]
		public string Description { get; set; }

		[DataMember]
		public string Language { get; set; }

		[DataMember]
		public string Logo { get; set; }

		[DataMember]
		public string LogoUrl { get; set; }

		[DataMember]
		public string LongName { get; set; }

		[DataMember]
		public string ShortName { get; set; }
	}
	[DataContract]
	public class RatingMarketProperties
	{
		[DataMember]
		public IList<string> ExcludedDomains { get; set; }

		[DataMember]
		public string Market { get; set; }

		[DataMember]
		public bool RestrictMetadata { get; set; }

		[DataMember]
		public bool RestrictPurchase { get; set; }
	}
	[DataContract]
	public class RatingsContract
	{
		[DataMember]
		public Dictionary<string, RatingBoard> RatingBoards { get; set; }
	}
}
namespace System.Runtime.CompilerServices
{
	internal static class IsExternalInit
	{
	}
}
namespace StoreInstaller
{
	public class App : Application
	{
		public static string StoreInstallerClientId = "StoreInstaller";

		private bool _contentLoaded;

		[DebuggerNonUserCode]
		[GeneratedCode("PresentationBuildTasks", "10.0.12.0")]
		public void InitializeComponent()
		{
			if (!_contentLoaded)
			{
				_contentLoaded = true;
				StartupUri = new Uri("MainWindow.xaml", UriKind.Relative);
				Uri resourceLocator = new Uri("/StoreInstaller;component/app.xaml", UriKind.Relative);
				Application.LoadComponent(this, resourceLocator);
			}
		}

		[STAThread]
		[DebuggerNonUserCode]
		[GeneratedCode("PresentationBuildTasks", "10.0.12.0")]
		public static void Main()
		{
			App app = new App();
			app.InitializeComponent();
			app.Run();
		}
	}
	public class DialogWindow : Window, IComponentConnector
	{
		public enum DWMWINDOWATTRIBUTE
		{
			DWMWA_WINDOW_CORNER_PREFERENCE = 33
		}

		public enum DWM_WINDOW_CORNER_PREFERENCE
		{
			DWMWCP_DEFAULT,
			DWMWCP_DONOTROUND,
			DWMWCP_ROUND,
			DWMWCP_ROUNDSMALL
		}

		private bool _contentLoaded;

		private DialogViewModel ViewModel { get; }

		public DialogWindow(string messageText, string button1Text, string button2Text)
		{
			ViewModel = new DialogViewModel(messageText, button1Text, button2Text);
			DataContext = ViewModel;
			InitializeComponent();
			try
			{
				IntPtr hwnd = new WindowInteropHelper(Window.GetWindow(this)).EnsureHandle();
				DWMWINDOWATTRIBUTE attribute = DWMWINDOWATTRIBUTE.DWMWA_WINDOW_CORNER_PREFERENCE;
				DWM_WINDOW_CORNER_PREFERENCE pvAttribute = DWM_WINDOW_CORNER_PREFERENCE.DWMWCP_ROUND;
				DwmSetWindowAttribute(hwnd, attribute, ref pvAttribute, 4u);
			}
			catch
			{
			}
		}

		private void Button1_Click(object sender, RoutedEventArgs e)
		{
			DialogResult = true;
			Close();
		}

		private void Button2_Click(object sender, RoutedEventArgs e)
		{
			DialogResult = false;
			Close();
		}

		[DllImport("dwmapi.dll", CharSet = CharSet.Unicode, PreserveSig = false)]
		internal static extern void DwmSetWindowAttribute(IntPtr hwnd, DWMWINDOWATTRIBUTE attribute, ref DWM_WINDOW_CORNER_PREFERENCE pvAttribute, uint cbAttribute);

		[DebuggerNonUserCode]
		[GeneratedCode("PresentationBuildTasks", "10.0.12.0")]
		public void InitializeComponent()
		{
			if (!_contentLoaded)
			{
				_contentLoaded = true;
				Uri resourceLocator = new Uri("/StoreInstaller;component/dialogwindow.xaml", UriKind.Relative);
				Application.LoadComponent(this, resourceLocator);
			}
		}

		[DebuggerNonUserCode]
		[GeneratedCode("PresentationBuildTasks", "10.0.12.0")]
		internal Delegate _CreateDelegate(Type delegateType, string handler)
		{
			return Delegate.CreateDelegate(delegateType, this, handler);
		}

		[DebuggerNonUserCode]
		[GeneratedCode("PresentationBuildTasks", "10.0.12.0")]
		[EditorBrowsable(EditorBrowsableState.Never)]
		void IComponentConnector.Connect(int connectionId, object target)
		{
			_contentLoaded = true;
		}
	}
	internal static class AppActivation
	{
		public static async Task<bool> ActivateAsync(StoreEventLogger eventLogger, string packageFamilyName)
		{
			_ = 1;
			try
			{
				Package package = new PackageManager().FindPackagesForUser(string.Empty, packageFamilyName).FirstOrDefault();
				bool flag = package != null;
				AppListEntry appListEntry = default;
				if (flag)
				{
					appListEntry = (await package.GetAppListEntriesAsync()).FirstOrDefault();
					flag = appListEntry != null;
				}
				if (flag)
				{
					return await appListEntry.LaunchAsync();
				}
			}
			catch (Exception exception_Details)
			{
				eventLogger.LogException("Exception while activating PFN " + packageFamilyName, exception_Details, 32u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\AppActivation.cs", "ActivateAsync");
			}
			return false;
		}
	}
	internal static class AssemblyExtensions
	{
		public static IEnumerable<Type> GetLoadableTypes(this Assembly assembly)
		{
			if ((object)assembly == null)
			{
				return Enumerable.Empty<Type>();
			}
			try
			{
				return assembly.GetTypes();
			}
			catch (ReflectionTypeLoadException ex)
			{
				return ex.Types.Where((Type t) => t != null);
			}
		}
	}
	public class MultiInstanceHandler : IDisposable
	{
		private static readonly string mutexGuid = "{f6bec8ba-58ff-4dfc-9981-2ec5ebd23734}";

		private Mutex _mutex;

		private bool _hasHandle;

		private bool _isDisposed;

		private const string SilentCommandLineSwitch = "--silent";

		private const string AllUsersCommandLineSwitch = "--allusers";

		private const string UninstallCommandLineSwitch = "--uninstall";

		public bool AllowNewInstance
		{
			get
			{
				if (_mutex != null)
				{
					return _hasHandle;
				}
				return false;
			}
		}

		public MultiInstanceHandler(string productId)
		{
			try
			{
				string name = "Global\\" + mutexGuid + "-" + productId.ToUpperInvariant();
				MutexAccessRule rule = new MutexAccessRule(new SecurityIdentifier(WellKnownSidType.WorldSid, null), MutexRights.FullControl, AccessControlType.Allow);
				MutexSecurity mutexSecurity = new MutexSecurity();
				mutexSecurity.AddAccessRule(rule);
				_mutex = new Mutex(initiallyOwned: false, name, out var _, mutexSecurity);
				try
				{
					_hasHandle = _mutex.WaitOne(0, exitContext: false);
				}
				catch (AbandonedMutexException)
				{
					_hasHandle = true;
				}
			}
			catch
			{
				_hasHandle = false;
				_mutex?.Dispose();
				_mutex = null;
			}
		}

		public static bool IsSilentInstall()
		{
			return Environment.GetCommandLineArgs().Contains("--silent", StringComparer.OrdinalIgnoreCase);
		}

		public static bool IsAllUsersInstall()
		{
			return Environment.GetCommandLineArgs().Contains("--allusers", StringComparer.OrdinalIgnoreCase);
		}

		public static bool IsUninstallMode()
		{
			return Environment.GetCommandLineArgs().Contains("--uninstall", StringComparer.OrdinalIgnoreCase);
		}

		public static void Exit(int exitCode, PayloadV1 payload, StoreEventLogger eventLogger, bool isAllUsersMode = false)
		{
			if (isAllUsersMode)
			{
				RegistryWriter.WriteResultKeys(exitCode, payload, eventLogger);
			}
			Environment.Exit(exitCode);
		}

		public static void SetExitCode(int exitCode, PayloadV1 payload, StoreEventLogger eventLogger, bool isAllUsersMode = false)
		{
			if (isAllUsersMode)
			{
				RegistryWriter.WriteResultKeys(exitCode, payload, eventLogger);
			}
			Environment.ExitCode = exitCode;
		}

		public static bool Relaunch(StoreEventLogger eventLogger)
		{
			try
			{
				eventLogger.LogInformation("Running as SYSTEM. Attempting to relaunch as current user via explorer.exe.", 106u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\MultiInstanceHandler.cs", "Relaunch");
				if (RelaunchAsCurrentUser())
				{
					eventLogger.LogInformation("Relaunch initiated. Exiting SYSTEM process.", 109u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\MultiInstanceHandler.cs", "Relaunch");
					return true;
				}
				eventLogger.LogWarning("Failed to relaunch as current user. Process.Start returned null. Falling back to Store launch.", 114u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\MultiInstanceHandler.cs", "Relaunch");
				return false;
			}
			catch (Exception exception_Details)
			{
				eventLogger.LogException("Failed to relaunch as current user. Falling back to Store launch.", exception_Details, 120u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\MultiInstanceHandler.cs", "Relaunch");
				return false;
			}
		}

		public static bool IsRunningAsAdmin(StoreEventLogger eventLogger)
		{
			try
			{
				using WindowsIdentity ntIdentity = WindowsIdentity.GetCurrent();
				return new WindowsPrincipal(ntIdentity).IsInRole(WindowsBuiltInRole.Administrator);
			}
			catch (Exception exception_Details)
			{
				eventLogger?.LogException("Failed to determine if running as admin.", exception_Details, 141u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\MultiInstanceHandler.cs", "IsRunningAsAdmin");
				return false;
			}
		}

		public static bool IsRunningAsSystem(StoreEventLogger eventLogger)
		{
			try
			{
				using WindowsIdentity windowsIdentity = WindowsIdentity.GetCurrent();
				return windowsIdentity.IsSystem;
			}
			catch (Exception exception_Details)
			{
				eventLogger.LogException("Failed to determine if running as SYSTEM.", exception_Details, 160u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\MultiInstanceHandler.cs", "IsRunningAsSystem");
				return false;
			}
		}

		private static bool RelaunchAsCurrentUser()
		{
			string location = Assembly.GetEntryAssembly().Location;
			using Process process = Process.Start(new ProcessStartInfo
			{
				FileName = "explorer.exe",
				Arguments = "\"" + location + "\"",
				UseShellExecute = false
			});
			return process != null;
		}

		protected virtual void Dispose(bool disposing)
		{
			if (_isDisposed)
			{
				return;
			}
			if (disposing)
			{
				try
				{
					if (_hasHandle)
					{
						_hasHandle = false;
						_mutex.ReleaseMutex();
					}
				}
				catch
				{
				}
			}
			_mutex?.Dispose();
			_mutex = null;
			_isDisposed = true;
		}

		~MultiInstanceHandler()
		{
			Dispose(disposing: false);
		}

		public void Dispose()
		{
			Dispose(disposing: true);
			GC.SuppressFinalize(this);
		}
	}
	internal class RatingsService
	{
		private static readonly DataContractJsonSerializer serializer = new DataContractJsonSerializer(typeof(RatingsContract), new DataContractJsonSerializerSettings
		{
			KnownTypes = from t in typeof(RatingsContract).Assembly.GetLoadableTypes()
				where t.Namespace == "Microsoft.UniversalStore.DisplayCatalog.Contracts.Version7.Ratings" && t.Name != "RatingsContract"
				select t,
			UseSimpleDictionaryFormat = true
		});

		private readonly RatingsContract _ratingsContract;

		private RatingsService(RatingsContract ratingsContract)
		{
			_ratingsContract = ratingsContract;
		}

		public static async Task<RatingsService> CreateAsync(string market, string language)
		{
			using WebClient client = new WebClient();
			using MemoryStream stream = new MemoryStream(await client.DownloadDataTaskAsync("https://displaycatalog.mp.microsoft.com/v7.0/ratings?market=" + market + "&languages=" + language + "&domain=application").ConfigureAwait(continueOnCapturedContext: false));
			return new RatingsService((serializer.ReadObject((Stream)stream) as RatingsContract) ?? new RatingsContract());
		}

		public (RatingBoard Board, Rating Rating) Get(IEnumerable<string> ratingIds)
		{
			SortedList<int, (RatingBoard, Rating)> sortedList = new SortedList<int, (RatingBoard, Rating)>();
			foreach (RatingBoard value2 in _ratingsContract.RatingBoards.Values)
			{
				foreach (string ratingId in ratingIds)
				{
					if (value2.Ratings.TryGetValue(ratingId, out var value))
					{
						sortedList.Add(value2.MarketProperties[0].Priority, (value2, value));
						break;
					}
				}
			}
			if (sortedList.Count > 0)
			{
				return sortedList.Values[0];
			}
			RatingBoard ratingBoard = _ratingsContract.RatingBoards["Microsoft"];
			return (Board: ratingBoard, Rating: ratingBoard.Ratings["Microsoft:UR"]);
		}
	}
	internal static class StoreEnvironment
	{
		private const string ChinaMarket = "CN";

		public static string Region => new GeographicRegion().CodeTwoLetter;

		public static bool IsInChinaMarket => Region.Equals("CN", StringComparison.OrdinalIgnoreCase);

		public static string Culture { get; } = CultureInfo.CurrentUICulture.Name;
	}
	internal static class TagExtractor
	{
		public static readonly byte[] TRUSTED_HEADER_TAG = Encoding.UTF8.GetBytes("MSStoreTag001");

		public static readonly int TRUSTED_HEADER_TAG_LENGTH = TRUSTED_HEADER_TAG.Length;

		public static readonly int MAX_PAYLOAD_SIZE = 16384;

		public static readonly int UNTRUSTED_PAYLOAD_SIZE = 1024;

		private static readonly string PublicKeyResourceName = "StoreInstallerPublicKey.bin";

		public static PayloadV1 RetrieveMetadata(StoreEventLogger eventLogger, string exeFilePath)
		{
			try
			{
				X509Certificate2Collection x509Certificate2Collection = new X509Certificate2Collection();
				x509Certificate2Collection.Import(exeFilePath);
				foreach (X509Certificate2 item in x509Certificate2Collection)
				{
					if (item.Issuer != "CN=Unknown issuer" || item.Subject != "CN=Dummy certificate")
					{
						continue;
					}
					foreach (X509Extension extension in item.Extensions)
					{
						if (extension.Oid.Value == "1.3.6.1.4.1.11129.2.1.9999")
						{
							PayloadV1 payloadV = ExtractMetadata(extension.RawData, GetPublicKey);
							if (payloadV != null)
							{
								return payloadV;
							}
						}
					}
				}
			}
			catch (Exception exception_Details)
			{
				eventLogger?.LogException("Exception while reading image certificates", exception_Details, 120u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\TagExtractor.cs", "RetrieveMetadata");
			}
			return null;
		}

		private static RSA GetPublicKey()
		{
			return new X509Certificate2(CompressedBinaryResources.ReadAllBytes(PublicKeyResourceName)).GetRSAPublicKey();
		}

		private static PayloadV1 ExtractMetadata(byte[] rawData, Func<RSA> getPublicKey)
		{
			int i;
			for (i = 0; i < TRUSTED_HEADER_TAG_LENGTH; i++)
			{
				if (TRUSTED_HEADER_TAG[i] != rawData[i])
				{
					return null;
				}
			}
			int num = BitConverter.ToInt32(rawData, i);
			if (num >= MAX_PAYLOAD_SIZE)
			{
				return null;
			}
			i += 4;
			byte[] array = new byte[num];
			Array.Copy(rawData, i, array, 0, num);
			i += num;
			int num2 = BitConverter.ToInt32(rawData, i);
			if (num2 >= MAX_PAYLOAD_SIZE)
			{
				return null;
			}
			i += 4;
			byte[] array2 = new byte[num2];
			Array.Copy(rawData, i, array2, 0, num2);
			using (RSA rSA = getPublicKey())
			{
				if (!rSA.VerifyData(array2, array, HashAlgorithmName.SHA256, RSASignaturePadding.Pkcs1))
				{
					return null;
				}
			}
			using MemoryStream stream = new MemoryStream(array2);
			DeflateStream stream2 = new DeflateStream(stream, CompressionMode.Decompress);
			PayloadV1 payloadV = new DataContractJsonSerializer(typeof(PayloadV1), new DataContractJsonSerializerSettings
			{
				UseSimpleDictionaryFormat = true
			}).ReadObject((Stream)stream2) as PayloadV1;
			i = rawData.Length - UNTRUSTED_PAYLOAD_SIZE;
			UntrustedDataV1 untrustedDataV = UntrustedDataV1.FromByteArray(rawData, i);
			if (untrustedDataV != null)
			{
				string webId = untrustedDataV.WebId;
				if (webId != null && webId.Length > 0)
				{
					string webSessionId = untrustedDataV.WebSessionId;
					if (webSessionId != null && webSessionId.Length > 0)
					{
						payloadV.UntrustedData = untrustedDataV;
					}
				}
			}
			return payloadV;
		}

		private static int FindSubarray(byte[] input, byte[] search, int start = 0)
		{
			int num = search.Length;
			int num2 = input.Length - num;
			for (int i = start; i <= num2; i++)
			{
				int j;
				for (j = 0; j < num && search[j] == input[i + j]; j++)
				{
				}
				if (j == num)
				{
					return i;
				}
			}
			return -1;
		}
	}
	internal static class UserExtensions
	{
		private const string KNOWN_USER_PROPERTIES_AGEGROUP = "AgeGroup";

		public static async Task<LegalAgeGroupClassification> GetLegalAgeGroup(this User user)
		{
			if (user == null)
			{
				throw new ArgumentNullException("user");
			}
			string value = (await user.GetPropertyAsync("AgeGroup")) as string;
			if (string.IsNullOrEmpty(value))
			{
				return LegalAgeGroupClassification.MinorWithoutParentalConsent;
			}
			if (Enum.TryParse<LegalAgeGroupClassification>(value, ignoreCase: false, out var result))
			{
				return result;
			}
			return LegalAgeGroupClassification.Undefined;
		}
	}
	public static class Launcher
	{
		private const int LOAD_LIBRARY_SEARCH_SYSTEM32 = 2048;

		[DllImport("kernel32.dll", ExactSpelling = true)]
		[DefaultDllImportSearchPaths(DllImportSearchPath.System32)]
		[return: MarshalAs(UnmanagedType.Bool)]
		private static extern bool SetDefaultDllDirectories(int directoryFlags);

		[DllImport("kernel32.dll", ExactSpelling = true)]
		[DefaultDllImportSearchPaths(DllImportSearchPath.System32)]
		private static extern IntPtr GetCurrentProcess();

		[DllImport("kernel32.dll", CharSet = CharSet.Unicode, ExactSpelling = true, SetLastError = true)]
		[DefaultDllImportSearchPaths(DllImportSearchPath.System32)]
		[return: MarshalAs(UnmanagedType.U4)]
		private static extern uint GetModuleFileNameW(IntPtr hModule, StringBuilder lpFilename, uint nSize);

		[DllImport("psapi.dll", ExactSpelling = true, SetLastError = true)]
		[DefaultDllImportSearchPaths(DllImportSearchPath.System32)]
		private static extern bool EnumProcessModules(IntPtr hProcess, [Out] IntPtr lphModule, uint cb, out uint lpcbNeeded);

		[STAThread]
		public static void Main()
		{
			SetDefaultDllDirectories(2048);
			try
			{
				string moduleFileName = GetModuleFileName(IntPtr.Zero);
				string directoryName = System.IO.Path.GetDirectoryName(moduleFileName);
				IntPtr currentProcess = GetCurrentProcess();
				IntPtr[] array = new IntPtr[1024];
				GCHandle gCHandle = GCHandle.Alloc(array, GCHandleType.Pinned);
				IntPtr lphModule = gCHandle.AddrOfPinnedObject();
				if (!EnumProcessModules(currentProcess, lphModule, (uint)(array.Length * IntPtr.Size), out var lpcbNeeded))
				{
					MultiInstanceHandler.Exit(1625, null, null);
				}
				long num = lpcbNeeded / IntPtr.Size;
				for (int i = 0; i < num; i++)
				{
					string moduleFileName2 = GetModuleFileName(array[i]);
					if (moduleFileName2.StartsWith(directoryName) && moduleFileName2 != moduleFileName)
					{
						MultiInstanceHandler.Exit(1625, null, null);
					}
				}
				gCHandle.Free();
			}
			catch
			{
				LaunchStore();
				MultiInstanceHandler.Exit(1625, null, null);
			}
			LaunchPsi();
		}

		private static string GetModuleFileName(IntPtr moduleHandle)
		{
			StringBuilder stringBuilder = new StringBuilder(512);
			uint moduleFileNameW = GetModuleFileNameW(moduleHandle, stringBuilder, (uint)stringBuilder.Capacity);
			if (moduleFileNameW == 0 || moduleFileNameW == 512)
			{
				MultiInstanceHandler.Exit(1625, null, null);
			}
			return stringBuilder.ToString().ToUpper();
		}

		[MethodImpl(MethodImplOptions.NoInlining)]
		private static void LaunchPsi()
		{
			App.Main();
		}

		[MethodImpl(MethodImplOptions.NoInlining)]
		private static void LaunchStore()
		{
			if (!MultiInstanceHandler.IsSilentInstall())
			{
				string location = Assembly.GetEntryAssembly().Location;
				PayloadV1 payloadV = TagExtractor.RetrieveMetadata(null, location);
				Dictionary<string, string> queryParams = new Dictionary<string, string>
				{
					{ "productid", payloadV.ProductId },
					{ "ocid", payloadV.OptionalCampaignId },
					{ "referrer", "psi" },
					{
						"webid",
						payloadV.UntrustedData?.WebId
					},
					{
						"sessionid",
						payloadV.UntrustedData?.WebSessionId
					}
				};
				Process.Start(new UriBuilder("ms-windows-store://pdp").AddQueryParams(queryParams).Uri.AbsoluteUri);
			}
		}
	}
	public class MainWindow : Window, IComponentConnector
	{
		private StoreEventLogger eventLogger;

		private StoreAsimovLogger asimovLogger;

		private ILinkedEventLogger linkedEventLogger;

		private MultiInstanceHandler multiInstanceHandler;

		private bool _closeApproved;

		internal Grid Titlebar;

		internal Image WindowIcon;

		internal Grid InstallPanel;

		internal Border ContentArea;

		internal ProgressBar ProgressBar;

		internal Border CommandArea;

		internal TextBlock RedirectDots;

		internal Grid Shimmer;

		internal Rectangle Shimmer1;

		internal Rectangle Shimmer2;

		internal Rectangle Shimmer3;

		internal Rectangle Shimmer5;

		internal Rectangle Shimmer6;

		internal Rectangle Shimmer4;

		internal Grid LaunchStorePanel;

		internal Image LaunchStoreImage;

		internal TextBlock LaunchStoreText;

		private bool _contentLoaded;

		private InstallViewModel ViewModel { get; }

		public MainWindow()
		{
			StringResources.Initialize();
			Guid guid = Guid.NewGuid();
			eventLogger = new StoreEventLogger();
			asimovLogger = new StoreAsimovLogger(eventLogger)
			{
				ImpressionGuid = guid.ToString(),
				PageName = "psi",
				PageType = "psi",
				Flights = "",
				UserId = "",
				SkuId = "",
				Muid = ""
			};
			linkedEventLogger = new LinkedEventLogger(asimovLogger);
			ViewModel = new InstallViewModel(eventLogger, asimovLogger, linkedEventLogger);
			ViewModel.CloseWindow += OnCloseWindow;
			ViewModel.CompatibilityAvailable += ViewModel_CompatibilityAvailable;
			DataContext = ViewModel;
			InitializeComponent();
			ApplicationThemeManager.ApplySystemTheme();
			SetIcon();
			ViewModel.Init();
			eventLogger.LogInformation("Launch for pid " + ViewModel.ProductId + " - PSI version " + asimovLogger.GetAppVersion(), 53u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\MainWindow.xaml.cs", ".ctor");
			Task.Run(() =>
			{
				try
				{
					bool isWUServiceEnabled = WindowsUpdateStatusHelper.IsWindowsUpdateServiceEnabled(eventLogger);
					string storeAppVersion = StorePackageVersionHelper.TryGetStoreAppVersion(eventLogger);
					string storePurchaseAppVersion = StorePackageVersionHelper.TryGetPurchaseAppVersion(eventLogger);
					StoreAgentEventSource.Instance.Stats(isAutoUpdateEnabled: false, "", "", 0, 0L, storeAppVersion, storePurchaseAppVersion, 0, 0, 0, 0, 0, isWUServiceEnabled);
				}
				catch (Exception exception_Details)
				{
					eventLogger.LogException("Failed to emit StoreAgent Stats telemetry", exception_Details, 71u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\MainWindow.xaml.cs", ".ctor");
				}
			});
			if (MultiInstanceHandler.IsUninstallMode())
			{
				PayloadV1 payload = ViewModel.Payload;
				if (payload != null && payload.AutoUpdate)
				{
					eventLogger.LogInformation("Uninstall mode requested. No-op; exiting with success.", 78u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\MainWindow.xaml.cs", ".ctor");
					MultiInstanceHandler.Exit(0, ViewModel.Payload, eventLogger, ViewModel.IsAllUsersMode);
				}
			}
			if (MultiInstanceHandler.IsRunningAsSystem(eventLogger) && !ViewModel.IsAllUsersMode)
			{
				if (ViewModel.IsSilentMode)
				{
					eventLogger.LogWarning("Silent install as SYSTEM without --allusers is not supported.", 86u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\MainWindow.xaml.cs", ".ctor");
					MultiInstanceHandler.Exit(1612, ViewModel.Payload, eventLogger, ViewModel.IsAllUsersMode);
				}
				if (MultiInstanceHandler.Relaunch(eventLogger))
				{
					MultiInstanceHandler.Exit(0, ViewModel.Payload, eventLogger, ViewModel.IsAllUsersMode);
				}
				else if (!ViewModel.IsSilentMode)
				{
					ViewModel.OpenStore();
				}
				else
				{
					MultiInstanceHandler.Exit(1612, ViewModel.Payload, eventLogger, ViewModel.IsAllUsersMode);
				}
			}
			multiInstanceHandler = new MultiInstanceHandler(ViewModel.ProductId);
			Task.Run(async () =>
			{
				if (multiInstanceHandler.AllowNewInstance)
				{
					bool flag = !ViewModel.IsSilentMode;
					if (ViewModel.IsTencentProduct)
					{
						flag = false;
					}
					if (flag)
					{
						await Dispatcher.BeginInvoke((Action)(() =>
						{
							if (!ViewModel.IsCompatible.HasValue)
							{
								InstallPanel.Visibility = Visibility.Visible;
								LaunchStorePanel.Visibility = Visibility.Collapsed;
							}
							ShowInTaskbar = true;
							Visibility = Visibility.Visible;
						}));
					}
					try
					{
						await ViewModel.RunAsync();
						return;
					}
					catch (Exception ex)
					{
						eventLogger.LogException("Unhandled exception", ex, 140u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\MainWindow.xaml.cs", ".ctor");
						if (!ViewModel.IsSilentMode)
						{
							ViewModel.OpenStore();
						}
						else
						{
							MultiInstanceHandler.Exit(ex.HResult, ViewModel.Payload, eventLogger, ViewModel.IsAllUsersMode);
						}
						return;
					}
				}
				MultiInstanceHandler.Exit(1618, ViewModel.Payload, eventLogger, ViewModel.IsAllUsersMode);
			});
		}

		private void ViewModel_CompatibilityAvailable(object sender, EventArgs e)
		{
			ViewModel.CompatibilityAvailable -= ViewModel_CompatibilityAvailable;
			Dispatcher.BeginInvoke((Action)(() =>
			{
				ManageStates();
			}));
		}

		private async void ManageStates()
		{
			WindowIcon.Source = new BitmapImage(GetImage("StoreAppList"));
			if (ViewModel.IsCompatible == true)
			{
				LaunchStorePanel.Visibility = Visibility.Collapsed;
				InstallPanel.Visibility = Visibility.Visible;
				return;
			}
			InstallPanel.Visibility = Visibility.Collapsed;
			eventLogger.LogWarning("Product is not compatible with this device", 178u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\MainWindow.xaml.cs", "ManageStates");
			LaunchStoreImage.Source = new BitmapImage(GetImage("StoreLogo"));
			LaunchStoreText.Text = StringResources.GetLocalizedString("GenericErrorDetails");
			LaunchStorePanel.Visibility = Visibility.Visible;
			await Task.Delay(3000);
			if (!ViewModel.IsSilentMode)
			{
				ViewModel.OpenStore();
			}
			else
			{
				MultiInstanceHandler.Exit(1612, ViewModel.Payload, eventLogger, ViewModel.IsAllUsersMode);
			}
		}

		private void OnCloseWindow(object sender, EventArgs e)
		{
			Dispatcher.BeginInvoke(new Action(Close));
		}

		private async void CloseWindow_Click(object sender, RoutedEventArgs e)
		{
			await ViewModel.WaitForSFEdgeTaskAsync();
			await ViewModel.WaitForEntitlementTaskAsync();
			asimovLogger.PageAction(PageActionBehavior.WindowClose, new TelemetryContentDetails(ViewModel.ProductId));
			Close();
		}

		private void MinimizeWindow_Click(object sender, RoutedEventArgs e)
		{
			WindowState = WindowState.Minimized;
		}

		private void ActionButton_Click(object sender, RoutedEventArgs e)
		{
			ViewModel.HandleActionButtonClickAsync();
		}

		private void SecondaryAction_Click(object sender, RoutedEventArgs e)
		{
			ViewModel.HandleSecondaryActionClick();
		}

		private void Window_Loaded(object sender, RoutedEventArgs e)
		{
		}

		private Uri GetImage(string name)
		{
			ApplicationTheme applicationTheme = ApplicationThemeManager.GetAppTheme();
			if (applicationTheme == ApplicationTheme.HighContrast)
			{
				applicationTheme = ApplicationTheme.Dark;
			}
			if (applicationTheme != ApplicationTheme.Dark)
			{
				applicationTheme = ApplicationTheme.Light;
			}
			return new Uri($"pack://application:,,,/Resources/{name}.{applicationTheme}.png");
		}

		private void SetIcon()
		{
			ApplicationTheme appTheme = ApplicationThemeManager.GetAppTheme();
			if (appTheme == ApplicationTheme.Dark || appTheme == ApplicationTheme.HighContrast)
			{
				Uri bitmapUri = new Uri("pack://application:,,,/Resources/app.Dark.ico");
				Application.Current.MainWindow.Icon = BitmapFrame.Create(bitmapUri);
			}
		}

		private async void Window_Closing(object sender, CancelEventArgs e)
		{
			if (_closeApproved)
			{
				multiInstanceHandler?.Dispose();
				return;
			}
			if (!ViewModel.IsInstalling)
			{
				multiInstanceHandler?.Dispose();
				return;
			}
			e.Cancel = true;
			if (!ViewModel.ShowCloseConfirmation || !IsVisible || !((!new DialogWindow(StringResources.GetLocalizedString("CloseInstallerConfirmation"), StringResources.GetLocalizedString("CloseInstallerButtonYes"), StringResources.GetLocalizedString("CloseInstallerButtonNo"))
			{
				Owner = this
			}.ShowDialog()) ?? true))
			{
				await ViewModel.CancelInstallationAsync(isClosing: true);
				await ViewModel.DrainInstallAsync();
				_closeApproved = true;
				Close();
			}
		}

		[DebuggerNonUserCode]
		[GeneratedCode("PresentationBuildTasks", "10.0.12.0")]
		public void InitializeComponent()
		{
			if (!_contentLoaded)
			{
				_contentLoaded = true;
				Uri resourceLocator = new Uri("/StoreInstaller;component/mainwindow.xaml", UriKind.Relative);
				Application.LoadComponent(this, resourceLocator);
			}
		}

		[DebuggerNonUserCode]
		[GeneratedCode("PresentationBuildTasks", "10.0.12.0")]
		internal Delegate _CreateDelegate(Type delegateType, string handler)
		{
			return Delegate.CreateDelegate(delegateType, this, handler);
		}

		[DebuggerNonUserCode]
		[GeneratedCode("PresentationBuildTasks", "10.0.12.0")]
		[EditorBrowsable(EditorBrowsableState.Never)]
		void IComponentConnector.Connect(int connectionId, object target)
		{
			switch (connectionId)
			{
			case 1:
				((MainWindow)target).Closing += Window_Closing;
				((MainWindow)target).Loaded += Window_Loaded;
				break;
			case 2:
				Titlebar = (Grid)target;
				break;
			case 3:
				WindowIcon = (Image)target;
				break;
			case 4:
				InstallPanel = (Grid)target;
				break;
			case 5:
				ContentArea = (Border)target;
				break;
			case 6:
				ProgressBar = (ProgressBar)target;
				break;
			case 7:
				CommandArea = (Border)target;
				break;
			case 8:
				RedirectDots = (TextBlock)target;
				break;
			case 9:
				Shimmer = (Grid)target;
				break;
			case 10:
				Shimmer1 = (Rectangle)target;
				break;
			case 11:
				Shimmer2 = (Rectangle)target;
				break;
			case 12:
				Shimmer3 = (Rectangle)target;
				break;
			case 13:
				Shimmer5 = (Rectangle)target;
				break;
			case 14:
				Shimmer6 = (Rectangle)target;
				break;
			case 15:
				Shimmer4 = (Rectangle)target;
				break;
			case 16:
				LaunchStorePanel = (Grid)target;
				break;
			case 17:
				LaunchStoreImage = (Image)target;
				break;
			case 18:
				LaunchStoreText = (TextBlock)target;
				break;
			default:
				_contentLoaded = true;
				break;
			}
		}
	}
	internal enum LegalAgeGroupClassification
	{
		Undefined,
		MinorWithoutParentalConsent,
		MinorWithParentalConsent,
		Adult,
		NotAdult,
		MinorNoParentalConsentRequired
	}
	internal enum PsiAgeGroup
	{
		Undefined = 0,
		Everyone = 1,
		Minor = 2,
		NotAdult = 3,
		Adult = 4,
		Max = Adult
	}
	internal static class PsiAgeGroupHelper
	{
		public static PsiAgeGroup GetPsiAgeGroupFromLegalAgeGroup(LegalAgeGroupClassification legalAgeGroup)
		{
			return legalAgeGroup switch
			{
				LegalAgeGroupClassification.MinorWithoutParentalConsent => PsiAgeGroup.Minor, 
				LegalAgeGroupClassification.MinorWithParentalConsent => PsiAgeGroup.Minor, 
				LegalAgeGroupClassification.MinorNoParentalConsentRequired => PsiAgeGroup.Minor, 
				LegalAgeGroupClassification.NotAdult => PsiAgeGroup.NotAdult, 
				LegalAgeGroupClassification.Adult => PsiAgeGroup.Adult, 
				_ => PsiAgeGroup.Undefined, 
			};
		}
	}
	[EventSource(Name = "Microsoft.Store", Guid = "5F0B026E-BCC1-5001-95D3-65E170A11EFA")]
	internal class StoreAsimovLogger : TelemetryEventSource
	{
		private StoreEventLogger _eventLogger;

		private static readonly string AppVersion = "22609.1501.4.0_" + RuntimeInformation.ProcessArchitecture.ToString().ToLowerInvariant() + "_!2026/09/24:23:38:26!0!StoreInstaller.exe";

		public string ImpressionGuid { get; set; } = string.Empty;

		public string PageName { get; set; } = string.Empty;

		public string PageType { get; set; } = string.Empty;

		public string Flights { get; set; } = string.Empty;

		public string UserId { get; set; } = string.Empty;

		public string SkuId { get; set; } = string.Empty;

		public string Muid { get; set; } = string.Empty;

		public string ProductId { get; set; } = string.Empty;

		public CorrelationVector CorrelationVector { get; private set; } = new CorrelationVector(CorrelationVector.CorrelationVectorVersion.Version2);

		public StoreAsimovLogger(StoreEventLogger eventLogger)
			: base(TelemetryGroup.MicrosoftPartnerTelemetry)
		{
			_eventLogger = eventLogger;
		}

		public string GetAppVersion()
		{
			return AppVersion;
		}

		public void SetCorrelationVector(string cv)
		{
			if (cv.IndexOf('.') < 0)
			{
				cv += ".0";
			}
			CorrelationVector.ValidateCorrelationVectorDuringCreation = true;
			try
			{
				CorrelationVector = CorrelationVector.Set(cv);
			}
			catch (ArgumentException)
			{
			}
		}

		public void PageView(TelemetryContentDetails content, string referrer, string optionalCampaignId, string campaignId)
		{
			string text = content.ToJson().ToString();
			_eventLogger.LogInformation("[Telemetry] PageView: referrerUri = " + ConstructReferrerUri(referrer, optionalCampaignId, campaignId) + "; content = " + text, 62u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAsimovLogger.cs", "PageView");
			Write("PageView", new EventSourceOptions
			{
				Keywords = (EventKeywords)140737488355328L
			}, new
			{
				PartA_PrivTags = PartA_PrivTags.ProductAndServiceUsage,
				__TlgCV__ = CorrelationVector.Increment(),
				PartAExt_app = new
				{
					userId = UserId,
					ver = AppVersion
				},
				PartB_PageView = new
				{
					ver = "1.0",
					impressionGuid = ImpressionGuid,
					pageName = PageName,
					uri = "",
					referrerUri = ConstructReferrerUri(referrer, optionalCampaignId, campaignId),
					pageType = PageType,
					pageTags = "",
					product = ProductId,
					screenState = 0,
					actionType = "",
					behavior = 0,
					resHeight = 0,
					resWidth = 0,
					vpHeight = 0,
					vpWidth = 0,
					market = StoreEnvironment.Culture,
					region = StoreEnvironment.Region,
					content = text
				},
				cpv = true,
				isAadSignedIn = false,
				isMsaSignedIn = false,
				correlationVectorRoot = CorrelationVector.Base,
				muid = Muid,
				flightName = Flights,
				tasguid = ""
			});
		}

		public void PageAction(PageActionBehavior behavior, string content = "")
		{
			_eventLogger.LogInformation($"[Telemetry] PageAction: behavior = {behavior}; content = {content}", 109u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAsimovLogger.cs", "PageAction");
			Write("PageAction", new EventSourceOptions
			{
				Keywords = (EventKeywords)140737488355328L
			}, new
			{
				PartA_PrivTags = PartA_PrivTags.ProductAndServiceUsage,
				__TlgCV__ = CorrelationVector.Increment(),
				PartAExt_app = new
				{
					userId = UserId,
					ver = AppVersion
				},
				PartB_PageAction = new
				{
					ver = "1.0",
					impressionGuid = ImpressionGuid,
					pageName = PageName,
					uri = "",
					destUri = "",
					market = StoreEnvironment.Culture,
					region = StoreEnvironment.Region,
					pageType = "",
					pageTags = "",
					product = ProductId,
					screenState = 0,
					actionType = "",
					behavior = (int)behavior,
					contentVer = "",
					content = content
				},
				correlationVectorRoot = CorrelationVector.Base,
				availabilityId = "",
				xbox360ContentMediaId = "",
				skuId = SkuId,
				SkuType = "",
				price = "",
				displayPrice = "",
				remediationRequired = false,
				muid = Muid,
				flightName = Flights,
				forcePasswordPrompt = false,
				affirmationProductId = ""
			});
		}

		[NonEvent]
		public void PageAction(PageActionBehavior behavior, TelemetryContentDetails content)
		{
			PageAction(behavior, content.ToJson().ToString());
		}

		public void PurchaseBegin()
		{
			_eventLogger.LogInformation("[Telemetry] PurchaseBegin", 167u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAsimovLogger.cs", "PurchaseBegin");
			Write("PurchaseBegin", new EventSourceOptions
			{
				Keywords = (EventKeywords)140737488355328L,
				Tags = (EventTags)10485760
			}, new
			{
				PartA_PrivTags = PartA_PrivTags.ProductAndServiceUsage,
				__TlgCV__ = CorrelationVector.Increment(),
				PartAExt_app = new
				{
					userId = UserId,
					ver = AppVersion
				},
				PartB_PurchaseUpdate = new
				{
					ver = "1.0",
					productId = ProductId,
					skuId = SkuId,
					availabilityId = "",
					xbox360MediaId = "",
					parentProductId = ""
				},
				purchaseType = "Free",
				purchaseOrigination = App.StoreInstallerClientId,
				storeMarket = StoreEnvironment.Region,
				culture = StoreEnvironment.Culture,
				correlationVectorRoot = CorrelationVector.Base,
				muid = Muid,
				flightName = Flights,
				msaLessEligible = true,
				scenario = "Purchase",
				callerApplicationId = App.StoreInstallerClientId
			});
		}

		public void PurchaseOrderFulfillment(string state = "Success", string errorCode = "", string context = "PURCHASETYPE=<Free>")
		{
			_eventLogger.LogInformation("[Telemetry] PurchaseOrderFulfillment: state = " + state + "; errorCode = " + errorCode + "; context = " + context, 210u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAsimovLogger.cs", "PurchaseOrderFulfillment");
			Write("PurchaseOrderFulfillment", new EventSourceOptions
			{
				Keywords = (EventKeywords)140737488355328L,
				Tags = (EventTags)10485760
			}, new
			{
				PartA_PrivTags = PartA_PrivTags.ProductAndServiceUsage,
				__TlgCV__ = CorrelationVector.Increment(),
				PartAExt_app = new
				{
					userId = UserId,
					ver = AppVersion
				},
				PartB_PurchaseUpdate = new
				{
					ver = "1.0",
					productId = ProductId,
					skuId = SkuId,
					availabilityId = "",
					xbox360MediaId = "",
					parentProductId = ""
				},
				orderId = "",
				state = state,
				errorCode = errorCode,
				context = context,
				correlationVectorRoot = CorrelationVector.Base,
				muid = Muid,
				flightName = Flights,
				msaLessEligible = true,
				scenario = "Purchase",
				callerApplicationId = App.StoreInstallerClientId
			});
		}

		public void ContentUpdate(TelemetryContentDetails content)
		{
			string text = content.ToJson().ToString();
			_eventLogger.LogInformation("[Telemetry] ContentUpdate: content = " + text, 254u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAsimovLogger.cs", "ContentUpdate");
			Write("ContentUpdate", new EventSourceOptions
			{
				Keywords = (EventKeywords)140737488355328L
			}, new
			{
				PartA_PrivTags = PartA_PrivTags.ProductAndServiceUsage,
				__TlgCV__ = CorrelationVector.Increment(),
				PartAExt_app = new
				{
					userId = UserId,
					ver = AppVersion
				},
				PartB_ContentUpdate = new
				{
					ver = "1.0",
					impressionGuid = ImpressionGuid,
					pageName = PageName,
					uri = "",
					actionType = "",
					pageTags = "",
					behavior = 0,
					vpHeight = 0,
					vpWidth = 0,
					vScrollOffset = 0,
					hScrollOffset = 0,
					pageHeight = 0,
					market = StoreEnvironment.Culture,
					region = StoreEnvironment.Region,
					content = text,
					contentVer = ""
				},
				product = ProductId,
				correlationVectorRoot = CorrelationVector.Base,
				muid = Muid,
				flightName = Flights,
				assignmentContext = "",
				msaLessEligible = 0,
				xboxOnlyProduct = 0,
				buyBoxUpdate = 0,
				sfaPerfMetrics = "",
				sfaPerfMarkers = ""
			});
		}

		private string ConstructReferrerUri(string referrer, string optionalCampaignId, string campaignId)
		{
			StringBuilder stringBuilder = new StringBuilder("ms-windows-store://pdp/?mode=mini&productid=" + ProductId);
			if (!string.IsNullOrEmpty(referrer))
			{
				stringBuilder.Append("&referrer=" + Uri.EscapeUriString(referrer));
			}
			if (!string.IsNullOrEmpty(optionalCampaignId))
			{
				stringBuilder.Append("&ocid=" + Uri.EscapeUriString(optionalCampaignId));
			}
			if (!string.IsNullOrEmpty(campaignId))
			{
				stringBuilder.Append("&cid=" + Uri.EscapeUriString(campaignId));
			}
			return stringBuilder.ToString();
		}
	}
}
namespace StoreInstaller.Views
{
	public class MaturityRatingControl : UserControl, IComponentConnector
	{
		private bool _contentLoaded;

		public MaturityRatingControl()
		{
			InitializeComponent();
		}

		private void LongName_Click(object sender, RoutedEventArgs e)
		{
			Uri url = ((MaturityRatingViewModel)DataContext).Url;
			if ((object)url != null)
			{
				Process.Start(url.ToString());
			}
		}

		[DebuggerNonUserCode]
		[GeneratedCode("PresentationBuildTasks", "10.0.12.0")]
		public void InitializeComponent()
		{
			if (!_contentLoaded)
			{
				_contentLoaded = true;
				Uri resourceLocator = new Uri("/StoreInstaller;component/views/maturityratingcontrol.xaml", UriKind.Relative);
				Application.LoadComponent(this, resourceLocator);
			}
		}

		[DebuggerNonUserCode]
		[GeneratedCode("PresentationBuildTasks", "10.0.12.0")]
		[EditorBrowsable(EditorBrowsableState.Never)]
		void IComponentConnector.Connect(int connectionId, object target)
		{
			if (connectionId == 1)
			{
				((Button)target).Click += LongName_Click;
			}
			else
			{
				_contentLoaded = true;
			}
		}
	}
}
namespace StoreInstaller.ViewModels
{
	internal class DialogViewModel
	{
		public string MessageText { get; set; }

		public string Button1Text { get; set; }

		public string Button2Text { get; set; }

		public DialogViewModel()
		{
		}

		public DialogViewModel(string messageText, string button1Text, string button2Text)
		{
			MessageText = messageText;
			Button1Text = button1Text;
			Button2Text = button2Text;
		}
	}
	public sealed class IncompatibilityReason
	{
		public static readonly IncompatibilityReason None = new IncompatibilityReason();

		public static readonly IncompatibilityReason Expired = new IncompatibilityReason(StringResources.GetLocalizedString("GenericError"), StringResources.GetLocalizedString("GenericErrorDetails"));

		public static readonly IncompatibilityReason UnknownInstallerType = new IncompatibilityReason(StringResources.GetLocalizedString("GenericError"), StringResources.GetLocalizedString("GenericErrorDetails"));

		public static readonly IncompatibilityReason RegionNotAvailable = new IncompatibilityReason(StringResources.GetLocalizedString("RegionNotAvailable"), StringResources.GetLocalizedString("RegionNotAvailableDetails"), new Uri("ms-settings:regionlanguage"), StringResources.GetLocalizedString("OpenSettings"), isRetryEnabled: true);

		public static readonly IncompatibilityReason ArchitectureNotSupported = new IncompatibilityReason(StringResources.GetLocalizedString("ArchitectureNotSupported"), StringResources.GetLocalizedString("ArchitectureNotSupportedDetails"));

		public static readonly IncompatibilityReason OsVersionNotSupported = new IncompatibilityReason(StringResources.GetLocalizedString("OsVersionNotSupported"), "", new Uri("ms-settings:windowsupdate"), StringResources.GetLocalizedString("CheckForUpdatesButton"), isRetryEnabled: true);

		public static readonly IncompatibilityReason DeviceOffline = new IncompatibilityReason(StringResources.GetLocalizedString("DeviceOffline"), StringResources.GetLocalizedString("DeviceOfflineDetails"), new Uri("ms-settings:network"), StringResources.GetLocalizedString("NetworkSettings"), isRetryEnabled: true);

		public bool IsSecondaryActionEnabled => (object)SecondaryActionUri != null;

		public bool IsRetryEnabled { get; }

		public string StatusText { get; }

		public string DetailsText { get; }

		public Uri? SecondaryActionUri { get; }

		public string? SecondaryActionText { get; }

		private IncompatibilityReason(string statusText = "", string detailsText = "", Uri? secondaryActionUri = null, string? secondaryActionText = null, bool isRetryEnabled = false)
		{
			StatusText = statusText;
			DetailsText = detailsText;
			SecondaryActionUri = secondaryActionUri;
			SecondaryActionText = secondaryActionText;
			IsRetryEnabled = isRetryEnabled;
		}
	}
	internal class InstallViewModel : INotifyPropertyChanged
	{
		private const int _startupMessageTimeInMs = 1500;

		public const int StoreRedirectTimeInMs = 3000;

		private const int _autoCloseTimeInMs = 5000;

		private const int _autoUpdateUpToDateCloseTimeInMs = 3000;

		private const int _errorSmoothingTimerMs = 3000;

		private const int _entitlementTimeoutInMs = 500;

		private const int NonBlockingEntitlementMinBuild = 26100;

		private const int _numLaunchSparkProcessAttempts = 500;

		private const string _MicrosoftEveryoneId = "Microsoft:E";

		private const string _MicrosoftUnratedId = "Microsoft:UR";

		private static readonly Regex _appDataPathPattern = new Regex("^[A-Z]:\\\\Users\\\\[^\\\\]+\\\\AppData\\\\(Local|Roaming)");

		private static readonly Regex _guidPattern = new Regex("^\\{[0-9A-Fa-f]{8}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{12}\\}");

		private string TencentCatalogType = "Tencent";

		private const string WpmProductId = "9NBLGGH4NNS1";

		private const string WpmPackageFamilyName = "Microsoft.DesktopAppInstaller_8wekyb3d8bbwe";

		private static readonly Version MinWpmVersion = new Version(1, 28, 190, 0);

		private IInstaller _wpmUpdateInstaller;

		private Task<MaturityRatingViewModel> getMaturityTask = Task.FromResult<MaturityRatingViewModel>(null);

		private InstallManager _installManager;

		private IInstaller _installer;

		private string _statusText = string.Empty;

		private string _detailsText = string.Empty;

		private double _progressPercentage;

		private bool _isProgressIndeterminate;

		private Visibility _progressVisibility = Visibility.Collapsed;

		private readonly object _viewStateLock = new object();

		private InstallViewState _viewState;

		private InstallViewState _readyToInstallState = InstallViewState.ReadyToInstall;

		private Visibility _actionButtonVisibility = Visibility.Hidden;

		private bool _actionButtonEnabled = true;

		private string _actionButtonText = StringResources.GetLocalizedString("ActionButtonCancel");

		private bool? _isCompatible;

		private IncompatibilityReason _incompatibilityReason = IncompatibilityReason.None;

		private static readonly string _primaryAppearance = "Primary";

		private static readonly string _secondaryAppearance = "Secondary";

		private string _actionButtonAppearance = _primaryAppearance;

		private Visibility _secondaryActionVisibility = Visibility.Collapsed;

		private string _secondaryActionText = string.Empty;

		private string _redirectText = string.Empty;

		private Visibility _redirectTextVisibility = Visibility.Collapsed;

		private Task _SFEdgeTask;

		private Task _entitlementTask;

		private int _autoCloseState;

		private int _downloadUetState;

		private PayloadV1 _payload;

		private Product _product;

		private bool _autoInstall;

		private StoreEventLogger _eventLogger;

		private StoreAsimovLogger _asimovLogger;

		private ILinkedEventLogger _primaryLinkedEventLogger;

		private ILinkedEventLogger _secondaryLinkedEventLogger;

		private ILinkedEventLogger _retryLinkedEventLogger;

		private ILinkedEventLogger _sfEdgeLinkedEventLogger;

		private bool _hasEntitlement;

		private bool _prsFallbackAttempted;

		private bool _prsFallbackPending;

		private string _prsFallbackPrevState = string.Empty;

		private int _prsFallbackOpenHr;

		private bool _prsTransitionOpened;

		private string _prsTransitionCv = string.Empty;

		private int _installErrorHandlerActive;

		private bool _wpmWinMdLoadFailed;

		private Task _loadingComplete;

		private MaturityRatingViewModel _maturityRatingViewModel;

		public bool IsTencentProduct;

		public bool IsSilentMode;

		public bool IsAllUsersMode;

		internal PayloadV1 Payload => _payload;

		public string ProductId => _payload?.ProductId ?? string.Empty;

		private string CampaignId => _payload?.CampaignId ?? string.Empty;

		private string PackageFamilyName => (string)_payload?.PackageFamilyNames?.GetValue(0);

		private ILinkedEventLogger SFEdgeLinkedEventLogger => _sfEdgeLinkedEventLogger ?? _primaryLinkedEventLogger;

		public string OptionalCampaignId { get; set; }

		public MaturityRatingViewModel Rating
		{
			get
			{
				return _maturityRatingViewModel;
			}
			set
			{
				if (_maturityRatingViewModel != value)
				{
					_maturityRatingViewModel = value;
					RaisePropertyChanged("Rating");
				}
			}
		}

		public Product Product
		{
			get
			{
				return _product;
			}
			set
			{
				if (_product != value)
				{
					_product = value;
					RaisePropertyChanged("Product");
				}
			}
		}

		public string StatusText
		{
			get
			{
				return _statusText;
			}
			set
			{
				if (!(_statusText == value))
				{
					_statusText = value;
					RaisePropertyChanged("StatusText");
				}
			}
		}

		public string DetailsText
		{
			get
			{
				return _detailsText;
			}
			set
			{
				if (!(_detailsText == value))
				{
					_detailsText = value;
					RaisePropertyChanged("DetailsText");
				}
			}
		}

		public double ProgressPercentage
		{
			get
			{
				return _progressPercentage;
			}
			set
			{
				if (_progressPercentage != value)
				{
					_progressPercentage = value;
					RaisePropertyChanged("ProgressPercentage");
				}
			}
		}

		public bool IsProgressIndeterminate
		{
			get
			{
				return _isProgressIndeterminate;
			}
			set
			{
				if (_isProgressIndeterminate != value)
				{
					_isProgressIndeterminate = value;
					RaisePropertyChanged("IsProgressIndeterminate");
				}
			}
		}

		public Visibility ProgressVisibility
		{
			get
			{
				return _progressVisibility;
			}
			set
			{
				if (_progressVisibility != value)
				{
					_progressVisibility = value;
					RaisePropertyChanged("ProgressVisibility");
				}
			}
		}

		public Visibility ActionButtonVisibility
		{
			get
			{
				return _actionButtonVisibility;
			}
			private set
			{
				if (_actionButtonVisibility != value)
				{
					_actionButtonVisibility = value;
					RaisePropertyChanged("ActionButtonVisibility");
				}
			}
		}

		public bool ActionButtonEnabled
		{
			get
			{
				return _actionButtonEnabled;
			}
			private set
			{
				if (_actionButtonEnabled != value)
				{
					_actionButtonEnabled = value;
					RaisePropertyChanged("ActionButtonEnabled");
				}
			}
		}

		public bool? IsCompatible
		{
			get
			{
				return _isCompatible;
			}
			private set
			{
				if (_isCompatible != value)
				{
					_isCompatible = value;
					CompatibilityAvailable?.Invoke(this, EventArgs.Empty);
					RaisePropertyChanged("IsCompatible");
				}
			}
		}

		public string ActionButtonText
		{
			get
			{
				return _actionButtonText;
			}
			private set
			{
				if (!(_actionButtonText == value))
				{
					_actionButtonText = value;
					RaisePropertyChanged("ActionButtonText");
				}
			}
		}

		public string ActionButtonAppearance
		{
			get
			{
				return _actionButtonAppearance;
			}
			private set
			{
				if (!(_actionButtonAppearance == value))
				{
					_actionButtonAppearance = value;
					RaisePropertyChanged("ActionButtonAppearance");
				}
			}
		}

		public Visibility SecondaryActionVisibility
		{
			get
			{
				return _secondaryActionVisibility;
			}
			private set
			{
				if (_secondaryActionVisibility != value)
				{
					_secondaryActionVisibility = value;
					RaisePropertyChanged("SecondaryActionVisibility");
				}
			}
		}

		public string SecondaryActionText
		{
			get
			{
				return _secondaryActionText;
			}
			private set
			{
				if (!(_secondaryActionText == value))
				{
					_secondaryActionText = value;
					RaisePropertyChanged("SecondaryActionText");
				}
			}
		}

		public string RedirectText
		{
			get
			{
				return _redirectText;
			}
			private set
			{
				if (!(_redirectText == value))
				{
					_redirectText = value;
					RaisePropertyChanged("RedirectText");
				}
			}
		}

		public Visibility RedirectTextVisibility
		{
			get
			{
				return _redirectTextVisibility;
			}
			private set
			{
				if (_redirectTextVisibility != value)
				{
					_redirectTextVisibility = value;
					RaisePropertyChanged("RedirectTextVisibility");
				}
			}
		}

		public bool IsInstalling
		{
			get
			{
				InstallViewState viewState = _viewState;
				if ((uint)(viewState - 3) <= 1u)
				{
					return true;
				}
				return false;
			}
		}

		public bool ShowCloseConfirmation
		{
			get
			{
				if (_installer is WuInstaller && IsInstalling)
				{
					return !IsSilentMode;
				}
				return false;
			}
		}

		public event EventHandler CloseWindow;

		public event EventHandler CompatibilityAvailable;

		public event PropertyChangedEventHandler PropertyChanged;

		public InstallViewModel()
		{
		}

		public InstallViewModel(StoreEventLogger eventLogger, StoreAsimovLogger asimovLogger, ILinkedEventLogger linkedEventLogger)
		{
			_eventLogger = eventLogger;
			_asimovLogger = asimovLogger;
			_primaryLinkedEventLogger = linkedEventLogger;
			_installManager = new InstallManager(_eventLogger, _asimovLogger, _primaryLinkedEventLogger);
		}

		private bool SetViewState(InstallViewState newState, string statusText = "", string detailsText = "", int? exitCode = null)
		{
			if (IsSilentMode)
			{
				if ((uint)(newState - 6) > 1u)
				{
					if (newState == InstallViewState.Installed)
					{
						PayloadV1 payload = _payload;
						if (payload == null || !payload.AutoUpdate)
						{
							goto IL_0062;
						}
					}
					if (newState == InstallViewState.UpdateAvailable)
					{
						PayloadV1 payload2 = _payload;
						if (payload2 == null || !payload2.AutoUpdate)
						{
							goto IL_0062;
						}
					}
					if (newState != InstallViewState.ReadyToInstall || _autoInstall)
					{
						goto IL_0078;
					}
				}
				goto IL_0062;
			}
			goto IL_0078;
			IL_0078:
			lock (_viewStateLock)
			{
				if (_viewState == newState)
				{
					return false;
				}
				_viewState = newState;
				if (exitCode.HasValue)
				{
					MultiInstanceHandler.SetExitCode(exitCode.Value, _payload, _eventLogger, IsAllUsersMode);
				}
				InstallViewState viewState = _viewState;
				bool flag = ((viewState == InstallViewState.Loading || (uint)(viewState - 7) <= 1u) ? true : false);
				if (flag || (_viewState == InstallViewState.Incompatible && !_incompatibilityReason.IsRetryEnabled) || (_installer is WpmInstaller && IsInstalling))
				{
					goto IL_0132;
				}
				if (_viewState == InstallViewState.Installed)
				{
					PayloadV1 payload3 = _payload;
					if (payload3 != null && payload3.AutoUpdate)
					{
						goto IL_0132;
					}
				}
				int actionButtonVisibility = 0;
				goto IL_0133;
				IL_0133:
				ActionButtonVisibility = (Visibility)actionButtonVisibility;
				ActionButtonText = _viewState switch
				{
					InstallViewState.ReadyToInstall => StringResources.GetLocalizedString("ActionButtonInstall"), 
					InstallViewState.UpdateAvailable => StringResources.GetLocalizedString("ActionButtonUpdate"), 
					InstallViewState.Installed => StringResources.GetLocalizedString("ActionButtonOpen"), 
					InstallViewState.FailedToLaunch => StringResources.GetLocalizedString("ActionButtonInstalled"), 
					InstallViewState.Incompatible => StringResources.GetLocalizedString("ActionButtonRetry"), 
					_ => StringResources.GetLocalizedString("ActionButtonCancel"), 
				};
				ActionButtonAppearance = _viewState switch
				{
					InstallViewState.ReadyToInstall => _primaryAppearance, 
					InstallViewState.UpdateAvailable => _primaryAppearance, 
					InstallViewState.Installed => _primaryAppearance, 
					InstallViewState.Incompatible => _primaryAppearance, 
					InstallViewState.FailedToLaunch => _secondaryAppearance, 
					_ => _secondaryAppearance, 
				};
				flag = _viewState != InstallViewState.FailedToLaunch;
				ActionButtonEnabled = flag;
				ProgressVisibility = _viewState switch
				{
					InstallViewState.Starting => Visibility.Visible, 
					InstallViewState.InProgress => Visibility.Visible, 
					_ => Visibility.Collapsed, 
				};
				viewState = _viewState;
				flag = (uint)(viewState - 3) <= 1u;
				IsProgressIndeterminate = flag;
				if (_viewState == InstallViewState.RedirectToStore)
				{
					RedirectText = StringResources.GetLocalizedString("RedirectingToStore");
					RedirectTextVisibility = Visibility.Visible;
				}
				else
				{
					RedirectTextVisibility = Visibility.Collapsed;
				}
				SecondaryActionVisibility = ((_viewState != InstallViewState.Incompatible || !_incompatibilityReason.IsSecondaryActionEnabled) ? Visibility.Collapsed : Visibility.Visible);
				if (SecondaryActionVisibility == Visibility.Visible)
				{
					SecondaryActionText = _incompatibilityReason.SecondaryActionText;
				}
				int num = ((_viewState == InstallViewState.Installed) ? 1 : 0);
				ProgressPercentage = num;
				StatusText = statusText;
				DetailsText = detailsText;
				goto end_IL_0081;
				IL_0132:
				actionButtonVisibility = 1;
				goto IL_0133;
				end_IL_0081:;
			}
			return true;
			IL_0062:
			int exitCode2 = ((newState != InstallViewState.Installed) ? 1612 : 0);
			AutoCloseWindowWithTelemetry(exitCode2);
			return false;
		}

		public void Init()
		{
			string location = Assembly.GetEntryAssembly().Location;
			_payload = TagExtractor.RetrieveMetadata(_eventLogger, location);
			if (_payload?.InstallerType == "WPM")
			{
				try
				{
					if (!_installManager.LoadWpmWinMd())
					{
						_wpmWinMdLoadFailed = true;
					}
				}
				catch (Exception exception_Details)
				{
					_eventLogger.LogException("Failed to load WPM winmd", exception_Details, 574u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "Init");
					_wpmWinMdLoadFailed = true;
				}
			}
			if (_payload?.CatalogType == TencentCatalogType)
			{
				IsTencentProduct = true;
			}
			if (MultiInstanceHandler.IsAllUsersInstall())
			{
				PayloadV1 payload = _payload;
				if (payload != null && payload.AutoUpdate)
				{
					if (MultiInstanceHandler.IsRunningAsAdmin(_eventLogger))
					{
						IsAllUsersMode = true;
						IsSilentMode = true;
						string parentProcessName = ParentProcessHelper.GetParentProcessName();
						if (!string.IsNullOrEmpty(parentProcessName))
						{
							App.StoreInstallerClientId = "StoreInstaller_" + parentProcessName;
						}
					}
					else
					{
						_eventLogger.LogWarning("AllUsers requested but process is not elevated; exiting.", 605u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "Init");
						MultiInstanceHandler.Exit(740, _payload, _eventLogger);
					}
					goto IL_0156;
				}
			}
			if (MultiInstanceHandler.IsSilentInstall())
			{
				PayloadV1 payload2 = _payload;
				if (payload2 != null && payload2.AutoUpdate)
				{
					IsSilentMode = true;
				}
			}
			goto IL_0156;
			IL_0156:
			_SFEdgeTask = CallSFEdgeAsync();
		}

		public async Task RunAsync()
		{
			if (PayloadV1.Validate(_payload, StoreEnvironment.IsInChinaMarket))
			{
				OptionalCampaignId = (IsTencentProduct ? "StoreInstaller" : _payload.OptionalCampaignId);
				LinkedEventLogger.SetContext(_payload.CampaignId, OptionalCampaignId, _payload.DefaultLocale, _payload.UntrustedData?.WebId, _payload.UntrustedData?.WebSessionId);
				_primaryLinkedEventLogger.Write(new LinkedEventData.PageShownV2
				{
					type = PageType.StoreInstaller,
					id = ProductId,
					imp = (Guid.TryParse(_asimovLogger.ImpressionGuid, out var result) ? result : Guid.NewGuid()),
					tags = string.Empty,
					uri = string.Empty
				}, LinkedEventContextFactory.GetGeneralContext);
				_asimovLogger.ProductId = ProductId;
				_asimovLogger.Flights = _payload.Flights ?? string.Empty;
				LocalizationEntryV1 localizedProperties = _payload.GetLocalizedProperties(GlobalizationPreferences.Languages);
				UriBuilder uriBuilder = new UriBuilder(localizedProperties.Logo);
				NameValueCollection nameValueCollection = HttpUtility.ParseQueryString(uriBuilder.Query);
				nameValueCollection["w"] = "128";
				uriBuilder.Query = nameValueCollection.ToString();
				Product = new Product
				{
					Title = localizedProperties.Title,
					PublisherName = localizedProperties.Publisher,
					Logo = uriBuilder.Uri
				};
				if (_wpmWinMdLoadFailed)
				{
					await RetrieveMaturityTask();
					IsCompatible = true;
					RedirectToStore("WPM WinMD load failed");
					return;
				}
				if (IsWindowsUpdateBlockedByPolicy())
				{
					await RetrieveMaturityTask();
					IsCompatible = true;
					if (_payload.IsHarbor && !IsAllUsersMode)
					{
						_eventLogger.LogWarning("Windows Update blocked by policy (DoNotConnectToWindowsUpdateInternetLocations); using Package Retrieval Service instead", 671u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "RunAsync");
						_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "WUBlockedByPolicyUsePrs"));
						_primaryLinkedEventLogger.Write(new LinkedEventData.ContentShownV1
						{
							contentId = "WUBlockedByPolicyUsePrs"
						}, LinkedEventContextFactory.GetProductAndPageContext);
						_prsFallbackAttempted = true;
						DeferPrsFallbackOpen("WUBlocked", 0);
						await AttemptProductInstall("PackageRetrieval");
					}
					else
					{
						_eventLogger.LogWarning("Windows Update blocked by policy (DoNotConnectToWindowsUpdateInternetLocations); redirecting to Store", 691u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "RunAsync");
						_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "WUBlockedByPolicy"));
						_primaryLinkedEventLogger.Write(new LinkedEventData.ContentShownV1
						{
							contentId = "WUBlockedByPolicy"
						}, LinkedEventContextFactory.GetProductAndPageContext);
						RedirectToStore("Windows Update blocked by policy");
					}
					return;
				}
				bool shouldDirectlyInstallProduct = true;
				if (_payload.InstallerType == "WPM")
				{
					try
					{
						Package package = new PackageManager().FindPackagesForUser(string.Empty, "Microsoft.DesktopAppInstaller_8wekyb3d8bbwe").FirstOrDefault();
						if (package != null && new Version(package.Id.Version.Major, package.Id.Version.Minor, package.Id.Version.Build, package.Id.Version.Revision) < MinWpmVersion)
						{
							_eventLogger.LogInformation("WPM version below minimum required version. Attempting to update WPM", 714u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "RunAsync");
							_asimovLogger.ContentUpdate(new TelemetryContentDetails("9NBLGGH4NNS1", "", "WpmUpdateRequired"));
							_primaryLinkedEventLogger.Write(new LinkedEventData.ContentShownV1
							{
								contentId = "WpmUpdateRequired"
							}, LinkedEventContextFactory.GetProductAndPageContext);
							_wpmUpdateInstaller = _installManager.GetInstaller("WindowsUpdate");
							_wpmUpdateInstaller.InstallStatusUpdate += OnWpmUpdateInstallerStatusChanged;
							StatusText = StringResources.GetLocalizedString("RetrievingInformation");
							await RetrieveMaturityTask();
							IsCompatible = true;
							bool flag = await _wpmUpdateInstaller.CheckForUpdatesAsync("9NBLGGH4NNS1");
							if (flag)
							{
								flag = await _wpmUpdateInstaller.ResumeExistingInstallAsync("9NBLGGH4NNS1") != null;
							}
							if (flag)
							{
								shouldDirectlyInstallProduct = false;
								_viewState = InstallViewState.InProgress;
							}
						}
					}
					catch (Exception exception_Details)
					{
						_eventLogger.LogException("Exception while checking WPM version", exception_Details, 745u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "RunAsync");
					}
				}
				if (shouldDirectlyInstallProduct)
				{
					try
					{
						await RetrieveMaturityTask();
						await AttemptProductInstall();
					}
					catch (Exception exception_Details2)
					{
						_eventLogger.LogException("Exception during product install attempt", exception_Details2, 758u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "RunAsync");
						RedirectToStore("Exception during product install attempt");
					}
				}
			}
			else
			{
				_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "ProductUnavailable"));
				IsCompatible = false;
			}
		}

		private bool IsWindowsUpdateBlockedByPolicy()
		{
			string text = _payload?.InstallerType;
			if ((!(text == "WindowsUpdate") && !(text == "WindowsUpdateAllUsers")) || 1 == 0)
			{
				return false;
			}
			if (WindowsUpdateStatusHelper.IsBlockedByPolicy(_eventLogger))
			{
				_eventLogger.LogWarning("DoNotConnectToWindowsUpdateInternetLocations policy is enabled", 784u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "IsWindowsUpdateBlockedByPolicy");
				return true;
			}
			return false;
		}

		private async Task AttemptProductInstall(string installerTypeOverride = null)
		{
			string text = installerTypeOverride ?? _payload.InstallerType;
			if (installerTypeOverride == null && IsAllUsersMode && text == "WindowsUpdate")
			{
				text = "WindowsUpdateAllUsers";
			}
			_installer = _installManager.GetInstaller(text);
			IsCompatible = CheckProductCompatibility();
			if (IsCompatible != true)
			{
				IsCompatible = true;
				if (_incompatibilityReason.IsSecondaryActionEnabled)
				{
					await WaitForSFEdgeTaskAsync();
					if (SetViewState(InstallViewState.Incompatible, _incompatibilityReason.StatusText, _incompatibilityReason.DetailsText, 1612) && _incompatibilityReason.IsRetryEnabled)
					{
						if (_sfEdgeLinkedEventLogger == null)
						{
							_sfEdgeLinkedEventLogger = _primaryLinkedEventLogger;
						}
						_retryLinkedEventLogger = _primaryLinkedEventLogger.Clone();
						_retryLinkedEventLogger.Write(new LinkedEventData.ButtonShownV2
						{
							contentId = "RetryDownloadButton",
							contentType = "CtaButton",
							contentName = "Retry",
							contentSource = string.Empty,
							slot = -1,
							type = ButtonType.RetryDownload
						}, LinkedEventContextFactory.GetProductAndPageContext);
					}
				}
				else
				{
					RedirectToStore("", failedAgeRatingCheck: false, _incompatibilityReason.StatusText, _incompatibilityReason.DetailsText);
				}
				return;
			}
			if (IsCompatible.Value)
			{
				if (IsTencentProduct)
				{
					try
					{
						JsonObject jsonObject = new JsonObject
						{
							["storeAction"] = JsonValue.CreateNumberValue(1.0),
							["productId"] = JsonValue.CreateStringValue(ProductId),
							["autoInstall"] = JsonValue.CreateBooleanValue(input: true),
							["cid"] = JsonValue.CreateStringValue(CampaignId),
							["ocid"] = JsonValue.CreateStringValue(OptionalCampaignId ?? ""),
							["referrer"] = JsonValue.CreateStringValue("psi"),
							["webId"] = JsonValue.CreateStringValue(_payload?.UntrustedData?.WebId ?? ""),
							["webSessionId"] = JsonValue.CreateStringValue(_payload?.UntrustedData?.WebSessionId ?? ""),
							["launchArgs"] = JsonValue.CreateStringValue(_payload?.LaunchArgs ?? ""),
							["launchArguments"] = JsonValue.CreateStringValue(_payload?.LaunchArgs ?? "")
						};
						ForegroundHelper.AllowAnyProcessToTakeForeground();
						StoreSendRequestResult storeSendRequestResult = await StoreRequestHelper.SendRequestAsync(StoreContext.GetDefault(), 32u, jsonObject.ToString());
						if (storeSendRequestResult.ExtendedError != null)
						{
							_primaryLinkedEventLogger.Write(new LinkedEventData.ContentShownV1
							{
								contentId = "ErrorCode",
								contentType = storeSendRequestResult.ExtendedError.GetType().FullName,
								contentName = storeSendRequestResult.ExtendedError.HResult.ToString()
							}, LinkedEventContextFactory.GetProductAndPageContext);
							_eventLogger.LogWarning($"Tencent store request failed with extended error: {storeSendRequestResult.ExtendedError}", 874u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "AttemptProductInstall");
							RedirectToStore("Tencent store request failed");
						}
						else
						{
							AutoCloseWindowWithTelemetry(0);
						}
						return;
					}
					catch (Exception ex)
					{
						_primaryLinkedEventLogger.Write(new LinkedEventData.ContentShownV1
						{
							contentId = "ErrorCode",
							contentType = ex.GetType().FullName,
							contentName = ex.HResult.ToString()
						}, LinkedEventContextFactory.GetProductAndPageContext);
						_eventLogger.LogException("Exception while sending Tencent store request", ex, 893u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "AttemptProductInstall");
						RedirectToStore("Exception while sending Tencent store request");
						return;
					}
				}
				_installer.InstallStatusUpdate += OnInstallStatusChanged;
				StatusText = StringResources.GetLocalizedString("RetrievingInformation");
				bool ageRatingCheckPassed = await ExtendedInitAsync();
				bool flag = await _installer.IsProductInstalled(ProductId, PackageFamilyName);
				if (ageRatingCheckPassed | flag)
				{
					if (flag)
					{
						_loadingComplete?.Wait();
						bool flag2 = false;
						IInstaller installer = _installer;
						if ((installer is WuInstaller || installer is WpmInstaller) ? true : false)
						{
							_readyToInstallState = InstallViewState.UpdateAvailable;
							StatusText = StringResources.GetLocalizedString("CheckForUpdates");
							flag2 = await _installer.CheckForUpdatesAsync(ProductId);
						}
						if (flag2)
						{
							SetViewState(InstallViewState.UpdateAvailable);
							_primaryLinkedEventLogger.Write(new LinkedEventData.ButtonShownV2
							{
								contentId = "UpdateButton",
								contentType = "CtaButton",
								contentName = "Update",
								contentSource = string.Empty,
								slot = -1,
								type = ButtonType.Update
							}, LinkedEventContextFactory.GetProductAndPageContext);
							if (_payload.AutoUpdate)
							{
								_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "AutoUpdateTriggered"));
								_primaryLinkedEventLogger.Write(new LinkedEventData.ContentShownV1
								{
									contentId = "AutoUpdateTriggered"
								}, LinkedEventContextFactory.GetProductAndPageContext);
								HandleActionButtonClickAsync();
							}
						}
						else
						{
							installer = _installer;
							if ((installer is WuInstaller || installer is WpmInstaller) ? true : false)
							{
								SetViewState(InstallViewState.Installed, StringResources.GetLocalizedString("UpToDate"));
							}
							else
							{
								SetViewState(InstallViewState.Installed, StringResources.GetLocalizedString("AppAlreadyInstalled"));
							}
							_primaryLinkedEventLogger.Write(new LinkedEventData.ButtonShownV2
							{
								contentId = "OpenButton",
								contentType = "CtaButton",
								contentName = "Open",
								contentSource = string.Empty,
								slot = -1,
								type = ButtonType.Open
							}, LinkedEventContextFactory.GetProductAndPageContext);
							if (_payload.AutoUpdate)
							{
								Task.Run(async () =>
								{
									await Task.Delay(3000);
									AutoCloseWindowWithTelemetry(0);
								});
							}
						}
					}
					else
					{
						if (!_autoInstall)
						{
							SetViewState(InstallViewState.ReadyToInstall);
						}
						if (!_hasEntitlement)
						{
							_primaryLinkedEventLogger.Write(new LinkedEventData.ButtonShownV2
							{
								contentId = "GetButton",
								contentType = "CtaButton",
								contentName = "Get",
								contentSource = string.Empty,
								slot = -1,
								type = ButtonType.Get
							}, LinkedEventContextFactory.GetProductAndPageContext);
						}
						else
						{
							_primaryLinkedEventLogger.Write(new LinkedEventData.ButtonShownV2
							{
								contentId = "InstallButton",
								contentType = "CtaButton",
								contentName = "Install",
								contentSource = string.Empty,
								slot = -1,
								type = ButtonType.Install
							}, LinkedEventContextFactory.GetProductAndPageContext);
						}
						if (_autoInstall)
						{
							InstallProductAsync();
						}
					}
				}
				else
				{
					RedirectToStore("Age rating check failed, and product not already installed", failedAgeRatingCheck: true);
				}
			}
			_asimovLogger.PageView(new TelemetryContentDetails(ProductId), _payload.Referrer, OptionalCampaignId, CampaignId);
		}

		private async Task SwitchInstallerAndInstallAsync(string installerType, Exception originalWuError)
		{
			_installer = _installManager.GetInstaller(installerType);
			_installer.InstallStatusUpdate += OnInstallStatusChanged;
			await StartInstallAsync(originalWuError);
		}

		private bool CheckProductCompatibility()
		{
			if (!NetworkInterface.GetIsNetworkAvailable())
			{
				_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "DeviceOffline"));
				_incompatibilityReason = IncompatibilityReason.DeviceOffline;
				return false;
			}
			if (DateTimeOffset.UtcNow > DateTimeOffset.FromUnixTimeSeconds(_payload.Expires))
			{
				_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "Expired"));
				_incompatibilityReason = IncompatibilityReason.Expired;
				return false;
			}
			if (_installer == null)
			{
				_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "UnknownInstallerType"));
				_incompatibilityReason = IncompatibilityReason.UnknownInstallerType;
				return false;
			}
			if (!_payload.Markets.Contains(StoreEnvironment.Region))
			{
				_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "ProductUnavailable"));
				_incompatibilityReason = IncompatibilityReason.RegionNotAvailable;
				return false;
			}
			Architecture oSArchitecture = NativeArchitecture.OSArchitecture;
			_eventLogger?.LogInformation($"Native OS architecture detected: {oSArchitecture}", 1079u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "CheckProductCompatibility");
			_eventLogger?.LogInformation("Allowed architectures: " + string.Join(", ", _payload.MinimumOsVersion.Keys), 1080u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "CheckProductCompatibility");
			Version architectureMinimum = _payload.GetArchitectureMinimum(oSArchitecture);
			if ((object)architectureMinimum == null)
			{
				_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "CompatibilityArchitectureCheckFail"));
				_incompatibilityReason = IncompatibilityReason.ArchitectureNotSupported;
				return false;
			}
			if (Environment.OSVersion.Version < architectureMinimum)
			{
				_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "CompatibilityOSCheckFail"));
				_incompatibilityReason = IncompatibilityReason.OsVersionNotSupported;
				return false;
			}
			_incompatibilityReason = IncompatibilityReason.None;
			return true;
		}

		private async Task RetrieveMaturityTask()
		{
			if (!StoreEnvironment.IsInChinaMarket)
			{
				getMaturityTask = MaturityRatingViewModel.GetMaturityRatingAsync(_eventLogger, _payload.Ratings);
				await getMaturityTask;
				Task<MaturityRatingViewModel> task = getMaturityTask;
				if (task != null && task.Status == TaskStatus.RanToCompletion)
				{
					MaturityRatingViewModel result = getMaturityTask.Result;
					if (result != null)
					{
						if (result.Name.Equals("Microsoft:E", StringComparison.OrdinalIgnoreCase) || result.Name.Equals("Microsoft:UR", StringComparison.OrdinalIgnoreCase))
						{
							Rating = new MaturityRatingViewModel();
						}
						else
						{
							Rating = result;
						}
						return;
					}
				}
				_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "RatingUnavailable"));
				Rating = new MaturityRatingViewModel();
			}
			else
			{
				Rating = new MaturityRatingViewModel();
			}
		}

		private async Task<bool> ExtendedInitAsync()
		{
			_loadingComplete = Task.Delay(1500);
			Task<bool> getLicenseTask = _installer.CheckForLicenseAsync(ProductId);
			Task<string> getEditionTask = Task.Run((Func<string>)GetWindowsEdition);
			await Task.WhenAll(getLicenseTask, getEditionTask);
			if (getLicenseTask != null && getLicenseTask.Status == TaskStatus.RanToCompletion)
			{
				_hasEntitlement = getLicenseTask.Result;
			}
			if (!StoreEnvironment.IsInChinaMarket)
			{
				Task<MaturityRatingViewModel> task = getMaturityTask;
				if (task != null && task.Status == TaskStatus.RanToCompletion)
				{
					MaturityRatingViewModel result = getMaturityTask.Result;
					if (result != null)
					{
						bool flag = false;
						string result2 = getEditionTask.Result;
						if (result2 != null && result2.Length > 0 && (result2.IndexOf("Enterprise", StringComparison.OrdinalIgnoreCase) >= 0 || result2.IndexOf("Server", StringComparison.OrdinalIgnoreCase) >= 0 || result2.IndexOf("Workstation", StringComparison.OrdinalIgnoreCase) >= 0))
						{
							flag = true;
						}
						if (flag)
						{
							_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "EnterpriseEditionBypassAgeRatingCheck"));
							_autoInstall = true;
						}
						else
						{
							if (!_installManager.LoadStoreWinMd())
							{
								_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "StoreWinMdLoadFail"));
								return false;
							}
							(bool, bool) tuple = await MaturityRatingViewModel.VerifyRatingForCurrentUserAsync(_eventLogger, result);
							if (!tuple.Item1)
							{
								_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "CompatibilityAgeRatingCheckFail"));
								return false;
							}
							_autoInstall = tuple.Item2;
						}
						goto IL_02d8;
					}
				}
				_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "RatingUnavailable"));
				return false;
			}
			_autoInstall = true;
			goto IL_02d8;
			IL_02d8:
			if (IsSilentMode)
			{
				_autoInstall = true;
			}
			await _loadingComplete;
			return true;
		}

		private async Task CallSFEdgeAsync()
		{
			_ = 1;
			try
			{
				using HttpClient httpClient = new HttpClient();
				_eventLogger.LogInformation("Starting SFEdge call", 1215u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "CallSFEdgeAsync");
				string uriString = "https://storeedge.microsoft.com/v9.0/pages/home?market=US&locale=en-US&deviceFamily=Windows.Desktop&hydrateCount=3&deviceFamilyVersion=&architecture=x64&smode=false";
				HttpResponseMessage response = await httpClient.GetAsync(new Uri(uriString));
				if (response.IsSuccessStatusCode)
				{
					SFEdgeLinkedEventLogger.Write(new LinkedEventData.ContentShownV1
					{
						contentId = "ErrorCode",
						contentType = "SFEdgeCallSucceeded",
						contentName = "0x00000000"
					}, LinkedEventContextFactory.GetProductAndPageContext);
				}
				else
				{
					string arg = await response.Content.ReadAsStringAsync();
					SFEdgeLinkedEventLogger.Write(new LinkedEventData.ContentShownV1
					{
						contentId = "ErrorCode",
						contentType = "SFEdgeCallFailed",
						contentName = response.StatusCode.ToString()
					}, LinkedEventContextFactory.GetProductAndPageContext);
					_eventLogger.LogInformation($"SFEdge call failed with statusCode: {response.StatusCode} and responseBody: {arg}", 1242u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "CallSFEdgeAsync");
				}
			}
			catch (Exception ex)
			{
				_eventLogger.LogException("SFEdge call exception", ex, 1248u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "CallSFEdgeAsync");
				_asimovLogger.ContentUpdate(new TelemetryContentDetails(ProductId, "", "SFEdgeCallFailed"));
				SFEdgeLinkedEventLogger.Write(new LinkedEventData.ContentShownV1
				{
					contentId = "ErrorCode",
					contentType = "SFEdgeCallException",
					contentName = ex.HResult.ToString()
				}, LinkedEventContextFactory.GetProductAndPageContext);
			}
		}

		public async Task WaitForSFEdgeTaskAsync()
		{
			if (_SFEdgeTask == null)
			{
				return;
			}
			try
			{
				Task timeoutTask = Task.Delay(TimeSpan.FromMilliseconds(500.0));
				if (await Task.WhenAny(_SFEdgeTask, timeoutTask) == timeoutTask)
				{
					_eventLogger.LogInformation("SFEdge task timed out after 500ms", 1272u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "WaitForSFEdgeTaskAsync");
					SFEdgeLinkedEventLogger.Write(new LinkedEventData.ContentShownV1
					{
						contentId = "ErrorCode",
						contentType = "SFEdgeCallException",
						contentName = "0x80070102"
					}, LinkedEventContextFactory.GetProductAndPageContext);
				}
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Exception while waiting for SFEdge task", exception_Details, 1285u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "WaitForSFEdgeTaskAsync");
			}
		}

		public async Task WaitForEntitlementTaskAsync()
		{
			if (_entitlementTask == null)
			{
				return;
			}
			try
			{
				Task timeoutTask = Task.Delay(TimeSpan.FromMilliseconds(500.0));
				if (await Task.WhenAny(_entitlementTask, timeoutTask) == timeoutTask)
				{
					_eventLogger.LogInformation("Entitlement task timed out", 1300u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "WaitForEntitlementTaskAsync");
					_primaryLinkedEventLogger.Write(new LinkedEventData.ContentShownV1
					{
						contentId = "ErrorCode",
						contentType = "EntitlementCallTimeout",
						contentName = "0x80070102"
					}, LinkedEventContextFactory.GetProductAndPageContext);
				}
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Exception while waiting for entitlement task", exception_Details, 1313u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "WaitForEntitlementTaskAsync");
			}
		}

		private static string? GetWindowsEdition()
		{
			using RegistryKey registryKey = Registry.LocalMachine.OpenSubKey("SOFTWARE\\Microsoft\\Windows NT\\CurrentVersion");
			return registryKey?.GetValue("EditionID") as string;
		}

		public async Task<bool> InstallProductAsync()
		{
			((_secondaryLinkedEventLogger == null) ? _primaryLinkedEventLogger : _secondaryLinkedEventLogger).Write(new LinkedEventData.ButtonClickedV1(), LinkedEventContextFactory.GetProductAndPageAndContentContext);
			if (_readyToInstallState == InstallViewState.ReadyToInstall)
			{
				UetHelper.SendAcquisitionAsync(_payload?.ProductId, _eventLogger, _installManager.LoadStoreWinMd);
			}
			return await StartInstallAsync();
		}

		private async Task<bool> StartInstallAsync(Exception originalWuError = null)
		{
			_ = 3;
			try
			{
				ILinkedEventLogger logger = ((_secondaryLinkedEventLogger == null) ? _primaryLinkedEventLogger : _secondaryLinkedEventLogger);
				SetViewState(InstallViewState.Starting, StringResources.GetLocalizedString("CompatibilityCheck"));
				InstallStatus installStatus = await _installer.ResumeExistingInstallAsync(ProductId);
				if (installStatus != null)
				{
					if (IsAllUsersMode)
					{
						_eventLogger.LogWarning("All-users install blocked by existing install for " + ProductId, 1373u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "StartInstallAsync");
						_primaryLinkedEventLogger.Write(new LinkedEventData.InstallFailedV2
						{
							err = ErrorInfo.FromMessage("AlreadyRunning"),
							result = CompletionType.Failed
						}, LinkedEventContextFactory.GetProductAndPageAndContentContext);
						AutoCloseWindowWithTelemetry(1618);
						return false;
					}
					SetViewState(InstallViewState.InProgress, StringResources.GetLocalizedString("CompatibilityCheck"));
					UpdateProgressText(installStatus);
					EmitPendingPrsFallbackOpen();
					return true;
				}
				if (!_hasEntitlement)
				{
					if (Environment.OSVersion.Version.Build >= 26100)
					{
						_eventLogger.LogInformation($"OS build {Environment.OSVersion.Version.Build} is at or above {26100}; using non-blocking entitlement check", 1398u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "StartInstallAsync");
						_entitlementTask = _installer.GetProductEntitlementAsync(ProductId, CampaignId);
						_entitlementTask.ContinueWith((Task t) => _eventLogger.LogException("Exception while getting product entitlement", t.Exception, 1403u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "StartInstallAsync"), TaskContinuationOptions.OnlyOnFaulted);
					}
					else
					{
						_eventLogger.LogInformation($"OS build {Environment.OSVersion.Version.Build} is below {26100}; falling back to blocking entitlement check", 1408u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "StartInstallAsync");
						if (!(await _installer.GetProductEntitlementAsync(ProductId, CampaignId)))
						{
							RedirectToStore("Could not get entitlement for product");
							return false;
						}
					}
				}
				lock (_viewStateLock)
				{
					if (_viewState != InstallViewState.Starting)
					{
						return false;
					}
					SetViewState(InstallViewState.InProgress, StringResources.GetLocalizedString("CompatibilityCheck"));
				}
				TelemetryContentDetails telemetryContentDetails = new TelemetryContentDetails(ProductId);
				PageActionBehavior behavior = PageActionBehavior.Purchase;
				if (_hasEntitlement)
				{
					behavior = PageActionBehavior.Install;
					telemetryContentDetails.ContentId = "InstallButton";
					telemetryContentDetails.CTABehavior = -17;
				}
				else
				{
					telemetryContentDetails.ContentId = "Free";
					telemetryContentDetails.CTABehavior = -6;
				}
				_asimovLogger.PageAction(behavior, telemetryContentDetails);
				logger.Write(new LinkedEventData.InstallStartedV1(), LinkedEventContextFactory.GetProductAndPageAndContentContext);
				if (!(_installer is WpmInstaller))
				{
					_secondaryLinkedEventLogger = ((_secondaryLinkedEventLogger == null) ? _primaryLinkedEventLogger.Clone() : _secondaryLinkedEventLogger);
					_primaryLinkedEventLogger = _secondaryLinkedEventLogger.Clone();
					_secondaryLinkedEventLogger.Write(new LinkedEventData.ButtonShownV2
					{
						contentId = "CancelButton",
						contentType = "CtaButton",
						contentName = "Cancel",
						contentSource = string.Empty,
						slot = -1,
						type = ButtonType.CancelDownload
					}, LinkedEventContextFactory.GetProductAndPageContext);
				}
				if (!(_installer is WpmInstaller))
				{
					AppInstallTrackingClient.TrackPackagedInstallAsync(PackageFamilyName, ProductId, _eventLogger);
				}
				else
				{
					AppInstallTrackingClient.TrackUnpackagedInstallAsync(ProductId, _eventLogger);
				}
				InstallStatus installStatus2 = ((!(_installer is PackageRetrievalInstaller packageRetrievalInstaller)) ? (await _installer.BeginInstallAsync(ProductId, PackageFamilyName, CampaignId, _payload.Architecture)) : (await packageRetrievalInstaller.BeginInstallAsync(ProductId, PackageFamilyName, CampaignId, _payload.Architecture, originalWuError)));
				InstallStatus installStatus3 = installStatus2;
				if (installStatus3 == null)
				{
					RedirectToStore("Unable to start the install");
					return false;
				}
				EmitPendingPrsFallbackOpen();
				UpdateProgressText(installStatus3);
				return true;
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Exception while starting the install", exception_Details, 1489u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "StartInstallAsync");
				RedirectToStore();
				return false;
			}
		}

		private void DeferPrsFallbackOpen(string prevState, int openHResult)
		{
			_prsFallbackPending = true;
			_prsFallbackPrevState = prevState;
			_prsFallbackOpenHr = openHResult;
		}

		private void EmitPendingPrsFallbackOpen()
		{
			if (_prsFallbackPending)
			{
				_prsFallbackPending = false;
				_prsTransitionCv = StoreAgentTelemetryContext.TraceStateTransition(_eventLogger, ProductId, PackageFamilyName, _prsFallbackPrevState, "PRSFallback", _prsFallbackOpenHr);
				_prsTransitionOpened = true;
			}
		}

		public Task<bool> HandleActionButtonClickAsync()
		{
			return _viewState switch
			{
				InstallViewState.Incompatible => RetryInstallAsync(), 
				InstallViewState.ReadyToInstall => InstallProductAsync(), 
				InstallViewState.UpdateAvailable => InstallProductAsync(), 
				InstallViewState.Starting => CancelInstallationAsync(), 
				InstallViewState.InProgress => CancelInstallationAsync(), 
				InstallViewState.Installed => LaunchProductAsync(), 
				_ => Task.FromResult(result: false), 
			};
		}

		private async Task<bool> RetryInstallAsync()
		{
			ILinkedEventLogger linkedEventLogger = _retryLinkedEventLogger ?? _primaryLinkedEventLogger;
			linkedEventLogger.Write(new LinkedEventData.ButtonClickedV1(), LinkedEventContextFactory.GetProductAndPageAndContentContext);
			_primaryLinkedEventLogger = linkedEventLogger.Clone();
			_installManager.SetLinkedEventLogger(_primaryLinkedEventLogger);
			_secondaryLinkedEventLogger = null;
			_retryLinkedEventLogger = null;
			SetViewState(InstallViewState.Loading, StringResources.GetLocalizedString("CompatibilityCheck"));
			try
			{
				await RetrieveMaturityTask();
				await AttemptProductInstall();
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Exception during retry install attempt", exception_Details, 1571u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "RetryInstallAsync");
				RedirectToStore("Exception during retry install attempt");
			}
			return true;
		}

		public void HandleSecondaryActionClick()
		{
			if (_incompatibilityReason.IsSecondaryActionEnabled)
			{
				Process.Start(_incompatibilityReason.SecondaryActionUri?.AbsoluteUri);
			}
		}

		public async Task<bool> CancelInstallationAsync(bool isClosing = false)
		{
			if (_payload == null || !IsInstalling)
			{
				return false;
			}
			_secondaryLinkedEventLogger.Write(new LinkedEventData.ButtonClickedV1(), LinkedEventContextFactory.GetProductAndPageAndContentContext);
			SetViewState(_readyToInstallState);
			try
			{
				_asimovLogger.PageAction(PageActionBehavior.CancelDownload, new TelemetryContentDetails(ProductId));
				_secondaryLinkedEventLogger.Write(new LinkedEventData.InstallCompletedV1
				{
					result = CompletionType.Canceled
				}, LinkedEventContextFactory.GetProductAndPageAndContentContext);
				_installer.CancelInstall(ProductId);
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Exception while cancelling the install", exception_Details, 1619u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "CancelInstallationAsync");
			}
			if (!isClosing)
			{
				_secondaryLinkedEventLogger.Write(new LinkedEventData.ButtonShownV2
				{
					contentId = "InstallButton",
					contentType = "CtaButton",
					contentName = "Install",
					contentSource = string.Empty,
					slot = -1,
					type = ButtonType.Install
				}, LinkedEventContextFactory.GetProductAndPageAndContentContext);
			}
			await Task.CompletedTask;
			return true;
		}

		private async void OnWpmUpdateInstallerStatusChanged(object sender, InstallStatusUpdateEventArgs args)
		{
			if (_payload == null || !string.Equals(args?.Status?.ProductId, "9NBLGGH4NNS1"))
			{
				return;
			}
			InstallStatus status = args.Status;
			if (status.InstallState == InstallState.Error)
			{
				Task.Run(() => HandleInstallErrorAsync(status, "9NBLGGH4NNS1", _wpmUpdateInstaller));
			}
			else if (args.Status.InstallState == InstallState.Completed)
			{
				_eventLogger.LogInformation("WPM updated successfully. Attempting product install", 1657u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "OnWpmUpdateInstallerStatusChanged");
				_asimovLogger.ContentUpdate(new TelemetryContentDetails("9NBLGGH4NNS1", "", "WpmUpdateSucceeded"));
				_primaryLinkedEventLogger.Write(new LinkedEventData.ContentShownV1
				{
					contentId = "WpmUpdateSucceeded"
				}, LinkedEventContextFactory.GetProductAndPageContext);
				try
				{
					_wpmUpdateInstaller.InstallStatusUpdate -= OnWpmUpdateInstallerStatusChanged;
					await AttemptProductInstall();
				}
				catch (Exception exception_Details)
				{
					_eventLogger.LogException("Exception during product install attempt", exception_Details, 1673u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "OnWpmUpdateInstallerStatusChanged");
					RedirectToStore("Exception during product install attempt");
				}
			}
		}

		private void OnInstallStatusChanged(object sender, InstallStatusUpdateEventArgs args)
		{
			if (_payload != null && string.Equals(args?.Status?.ProductId, ProductId))
			{
				UpdateProgressText(args.Status);
			}
		}

		private void UpdateProgressText(InstallStatus status)
		{
			if (status == null)
			{
				return;
			}
			lock (_viewStateLock)
			{
				if (_viewState != InstallViewState.InProgress)
				{
					return;
				}
			}
			_eventLogger.LogInformation(string.Format("Progress for {0}: {1}{2}", status.ProductId, status.InstallState, (status.ErrorCode != null) ? (" ErrorCode:" + status.ErrorCode.ToString()) : string.Empty), 1705u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "UpdateProgressText");
			string empty = string.Empty;
			string detailsText = string.Empty;
			double progressPercentage = 0.0;
			bool isProgressIndeterminate = false;
			switch (status.InstallState)
			{
			default:
				return;
			case InstallState.Starting:
				empty = StringResources.GetLocalizedString("InstallationStarting");
				progressPercentage = ProgressPercentage;
				isProgressIndeterminate = true;
				break;
			case InstallState.Installing:
				empty = StringResources.GetLocalizedString("InstallationInProgress");
				if (_installer is WpmInstaller)
				{
					detailsText = StringResources.GetLocalizedString("ActionAnotherWindow");
				}
				progressPercentage = 1.0;
				isProgressIndeterminate = true;
				break;
			case InstallState.Paused:
			case InstallState.PausedLowBattery:
			case InstallState.PausedWiFiRecommended:
			case InstallState.PausedWiFiRequired:
				empty = StringResources.GetLocalizedString("InstallationPaused");
				progressPercentage = ProgressPercentage;
				break;
			case InstallState.Downloading:
			{
				if (Interlocked.Exchange(ref _downloadUetState, 1) == 0)
				{
					UetHelper.SendDownloadAsync(_payload?.ProductId, _eventLogger, _installManager.LoadStoreWinMd);
				}
				if (status.PercentComplete == 0.0)
				{
					empty = StringResources.GetLocalizedString("InstallationStarting");
					isProgressIndeterminate = true;
					break;
				}
				ulong num = status.BytesDownloaded;
				if (num + 1 == status.DownloadSizeInBytes && status.DownloadSizeInBytes > 1)
				{
					num = 1uL;
				}
				double num2 = (double)num / (double)status.DownloadSizeInBytes;
				empty = string.Format(StringResources.GetLocalizedString("InstallationDownloadingPercent"), (int)Math.Round(100.0 * num2));
				detailsText = FormatDownloadDetails(num, status.DownloadSizeInBytes);
				progressPercentage = num2;
				break;
			}
			case InstallState.Completed:
				HandleCompletedInstall(status.ErrorCode);
				return;
			case InstallState.Error:
				Task.Run(() => HandleInstallErrorAsync(status, ProductId, _installer));
				return;
			case InstallState.Canceled:
				_asimovLogger.PageAction(PageActionBehavior.CancelDownload, new TelemetryContentDetails(ProductId));
				_asimovLogger.PageAction(PageActionBehavior.InstallResult, new TelemetryContentDetails(ProductId, "InstallState.Canceled"));
				_primaryLinkedEventLogger.Write(new LinkedEventData.InstallCompletedV1
				{
					result = CompletionType.Canceled
				}, LinkedEventContextFactory.GetProductAndPageAndContentContext);
				if (IsSilentMode)
				{
					AutoCloseWindowWithTelemetry(1603);
					return;
				}
				if (_installer is WpmInstaller)
				{
					SetViewState(_readyToInstallState, StringResources.GetLocalizedString("WpmCancelled"), StringResources.GetLocalizedString("WpmCancelledDetails"));
				}
				else
				{
					SetViewState(_readyToInstallState);
				}
				_primaryLinkedEventLogger.Write(new LinkedEventData.ButtonShownV2
				{
					contentId = "InstallButton",
					contentType = "CtaButton",
					contentName = "Install",
					contentSource = string.Empty,
					slot = -1,
					type = ButtonType.Install
				}, LinkedEventContextFactory.GetProductAndPageContext);
				return;
			case InstallState.AcquiringLicense:
			case InstallState.RestoringData:
				return;
			}
			lock (_viewStateLock)
			{
				if (_viewState == InstallViewState.InProgress)
				{
					StatusText = empty;
					DetailsText = detailsText;
					IsProgressIndeterminate = isProgressIndeterminate;
					ProgressPercentage = progressPercentage;
				}
			}
		}

		private async Task HandleInstallErrorAsync(InstallStatus status, string productId, IInstaller installer)
		{
			if (Interlocked.CompareExchange(ref _installErrorHandlerActive, 1, 0) != 0)
			{
				return;
			}
			try
			{
				await HandleInstallErrorCoreAsync(status, productId, installer);
			}
			finally
			{
				Interlocked.Exchange(ref _installErrorHandlerActive, 0);
			}
		}

		private async Task HandleInstallErrorCoreAsync(InstallStatus status, string productId, IInstaller installer)
		{
			await Task.Delay(3000);
			lock (_viewStateLock)
			{
				if (_viewState != InstallViewState.InProgress)
				{
					return;
				}
			}
			if (status.ErrorCode?.HResult == WPMErrors.ShellExecuteInstallFailed)
			{
				if (IsSilentMode)
				{
					AutoCloseWindowWithTelemetry(1603);
				}
				else
				{
					SetViewState(_readyToInstallState, StringResources.GetLocalizedString("ErrorWpmInstallerError"), StringResources.GetLocalizedString("ErrorWpmInstallerErrorDetails"), 1603);
				}
				return;
			}
			InstallState installState = await installer.GetInstallStateAsync(productId);
			if (installState != InstallState.Error && installState != InstallState.Unknown)
			{
				return;
			}
			if (!_prsFallbackAttempted && string.Equals(productId, ProductId) && _payload.IsHarbor && _payload.InstallerType == "WindowsUpdate" && _readyToInstallState != InstallViewState.UpdateAvailable && !IsAllUsersMode)
			{
				_prsFallbackAttempted = true;
				int num = status.ErrorCode?.HResult ?? 0;
				_eventLogger.LogWarning($"Windows Update install failed for {productId} (0x{num:X8}); falling back to Package Retrieval Service", 1918u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "HandleInstallErrorCoreAsync");
				_asimovLogger.ContentUpdate(new TelemetryContentDetails(productId, "", "WuFailedUsePrs"));
				DeferPrsFallbackOpen("Error", num);
				installer.InstallStatusUpdate -= OnInstallStatusChanged;
				installer.CancelInstall(productId);
				await SwitchInstallerAndInstallAsync("PackageRetrieval", status.ErrorCode);
				return;
			}
			if (status.ErrorCode == null)
			{
				status.ErrorCode = Marshal.GetExceptionForHR(-2147467259);
			}
			_asimovLogger.PageAction(PageActionBehavior.InstallResult, new TelemetryContentDetails(ProductId, "InstallState.Error"));
			_primaryLinkedEventLogger.Write(new LinkedEventData.InstallFailedV2
			{
				err = ErrorInfo.FromException(status.ErrorCode),
				result = CompletionType.Failed
			}, LinkedEventContextFactory.GetProductAndPageAndContentContext);
			if (_prsTransitionOpened)
			{
				_prsTransitionOpened = false;
				StoreAgentTelemetryContext.TraceStateTransition(_eventLogger, ProductId, PackageFamilyName, "PRSFallback", "Error", status.ErrorCode?.HResult ?? (-2147467259), _prsTransitionCv);
			}
			RedirectToStore($"Install error {status.ErrorCode}");
		}

		private string FormatDownloadDetails(ulong bytesDownloaded, ulong downloadSizeInBytes)
		{
			return string.Format(StringResources.GetLocalizedString("InstallationDownloadProgressDetails"), ((double)bytesDownloaded / 1048576.0).ToString("0.0"), ((double)downloadSizeInBytes / 1048576.0).ToString("0.0"));
		}

		private void HandleCompletedInstall(Exception exception)
		{
			if (_prsTransitionOpened)
			{
				_prsTransitionOpened = false;
				StoreAgentTelemetryContext.TraceStateTransition(_eventLogger, ProductId, PackageFamilyName, "PRSFallback", "Success", 0, _prsTransitionCv);
			}
			_asimovLogger.PageAction(PageActionBehavior.InstallResult, new TelemetryContentDetails(ProductId, "InstallState.Completed"));
			_primaryLinkedEventLogger.Write(new LinkedEventData.InstallCompletedV1
			{
				result = CompletionType.Succeeded
			}, LinkedEventContextFactory.GetProductAndPageAndContentContext);
			bool flag;
			if (exception != null)
			{
				int hResult = exception.HResult;
				if ((uint)(hResult - -1978334967) <= 2u)
				{
					flag = true;
					goto IL_00b1;
				}
			}
			flag = false;
			goto IL_00b1;
			IL_00b1:
			if (flag)
			{
				if (IsSilentMode)
				{
					AutoCloseWindowWithTelemetry(3010);
				}
				else
				{
					SetViewState(InstallViewState.Installed, StringResources.GetLocalizedString("WpmRebootRequired"), "", 3010);
				}
				return;
			}
			if (IsSilentMode)
			{
				AutoCloseWindowWithTelemetry(0);
				return;
			}
			_asimovLogger.PageAction(PageActionBehavior.Open, new TelemetryContentDetails(ProductId));
			_primaryLinkedEventLogger.Write(new LinkedEventData.ButtonShownV2
			{
				contentId = "OpenButton",
				contentType = "CtaButton",
				contentName = "Open",
				contentSource = string.Empty,
				slot = -1,
				type = ButtonType.Open
			}, LinkedEventContextFactory.GetProductAndPageContext);
			_primaryLinkedEventLogger.Write(new LinkedEventData.ButtonClickedV1(), LinkedEventContextFactory.GetProductAndPageAndContentContext);
			SetViewState(InstallViewState.LaunchingApp, string.Format(StringResources.GetLocalizedString("OpeningApp"), Product.Title), StringResources.GetLocalizedString("OpeningAppDetails"));
			Task.Run(async () =>
			{
				if (_installer is WpmInstaller)
				{
					for (int i = 0; i < 500; i++)
					{
						try
						{
							if (LaunchSparkApp())
							{
								break;
							}
						}
						catch (Exception)
						{
							await Task.Delay(TimeSpan.FromMilliseconds(10.0));
						}
					}
				}
				else if (_readyToInstallState == InstallViewState.UpdateAvailable || _installer is PackageRetrievalInstaller)
				{
					await AppActivation.ActivateAsync(_eventLogger, PackageFamilyName);
				}
				await Task.Delay(5000);
				AutoCloseWindowWithTelemetry(0);
			});
		}

		private async Task<bool> LaunchProductAsync()
		{
			if (IsSilentMode)
			{
				AutoCloseWindowWithTelemetry(0);
				return false;
			}
			bool flag = false;
			if (!string.IsNullOrEmpty(PackageFamilyName))
			{
				if (_installer is WpmInstaller)
				{
					try
					{
						flag = LaunchSparkApp();
					}
					catch (Exception exception_Details)
					{
						_eventLogger.LogException("Exception while launching spark app", exception_Details, 2090u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "LaunchProductAsync");
						flag = false;
					}
				}
				else
				{
					flag = await AppActivation.ActivateAsync(_eventLogger, PackageFamilyName);
				}
			}
			if (flag)
			{
				_asimovLogger.PageAction(PageActionBehavior.Open, new TelemetryContentDetails(ProductId));
				_primaryLinkedEventLogger.Write(new LinkedEventData.ButtonClickedV1(), LinkedEventContextFactory.GetProductAndPageAndContentContext);
				AutoCloseWindowWithTelemetry(0);
			}
			else
			{
				SetViewState(InstallViewState.FailedToLaunch, StringResources.GetLocalizedString("CannotOpen"), StringResources.GetLocalizedString("OpenAppFromStartMenu"));
			}
			return flag;
		}

		private bool LaunchSparkApp()
		{
			if (string.IsNullOrEmpty(PackageFamilyName))
			{
				return false;
			}
			bool flag = _appDataPathPattern.IsMatch(PackageFamilyName);
			bool flag2 = _guidPattern.IsMatch(PackageFamilyName);
			if (flag | flag2)
			{
				Environment.SpecialFolder[] folders;
				string text;
				if (flag)
				{
					text = _appDataPathPattern.Replace(PackageFamilyName, "");
					folders = new Environment.SpecialFolder[2]
					{
						Environment.SpecialFolder.LocalApplicationData,
						Environment.SpecialFolder.ApplicationData
					};
				}
				else
				{
					text = _guidPattern.Replace(PackageFamilyName, "");
					folders = new Environment.SpecialFolder[7]
					{
						Environment.SpecialFolder.ProgramFilesX86,
						Environment.SpecialFolder.ProgramFiles,
						Environment.SpecialFolder.SystemX86,
						Environment.SpecialFolder.System,
						Environment.SpecialFolder.Windows,
						Environment.SpecialFolder.LocalApplicationData,
						Environment.SpecialFolder.ApplicationData
					};
				}
				text = text.Replace('/', '\\');
				text = text.TrimStart('\\');
				string[] folderPaths = GetFolderPaths(folders);
				for (int i = 0; i < folderPaths.Length; i++)
				{
					string text2 = System.IO.Path.Combine(folderPaths[i], text);
					if (File.Exists(text2))
					{
						Process.Start(new ProcessStartInfo
						{
							UseShellExecute = true,
							FileName = text2
						});
						return true;
					}
				}
				return false;
			}
			Process.Start(new ProcessStartInfo
			{
				UseShellExecute = true,
				FileName = "shell:appsfolder\\" + PackageFamilyName
			});
			return true;
		}

		public static string[] GetFolderPaths(Environment.SpecialFolder[] folders)
		{
			List<string> list = new List<string>();
			for (int i = 0; i < folders.Length; i++)
			{
				string folderPath = Environment.GetFolderPath(folders[i]);
				if (!string.IsNullOrEmpty(folderPath))
				{
					list.Add(folderPath);
				}
			}
			return list.ToArray();
		}

		private void RedirectToStore(string reason = "", bool failedAgeRatingCheck = false, string? statusText = null, string? detailsText = null)
		{
			if (IsSilentMode)
			{
				_eventLogger.LogWarning("Silent install failed: " + reason, 2184u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "RedirectToStore");
				_asimovLogger.PageAction(PageActionBehavior.InstallResult, new TelemetryContentDetails(ProductId, "", "SilentInstallError"));
				AutoCloseWindowWithTelemetry(1612);
				return;
			}
			if (!string.IsNullOrEmpty(reason))
			{
				_eventLogger.LogWarning("Redirect to store: " + reason, 2192u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "RedirectToStore");
			}
			_loadingComplete?.Wait();
			if (statusText == null)
			{
				statusText = StringResources.GetLocalizedString("GenericError");
				detailsText = StringResources.GetLocalizedString("GenericErrorDetails");
			}
			if (failedAgeRatingCheck)
			{
				statusText = StringResources.GetLocalizedString("AgeRatingCheckFailed");
				detailsText = StringResources.GetLocalizedString("AgeRatingCheckFailedDetails");
			}
			if (SetViewState(InstallViewState.RedirectToStore, statusText, detailsText, 1612))
			{
				ThreadPool.QueueUserWorkItem(delegate
				{
					Thread.Sleep(3000);
					OpenStore();
				});
			}
		}

		public void RaisePropertyChanged(string propertyName)
		{
			PropertyChanged?.Invoke(this, new PropertyChangedEventArgs(propertyName));
		}

		public async void OpenStore()
		{
			bool redirectedToStore = false;
			try
			{
				if (await _installManager.GetInstaller("WindowsUpdate").IsProductInstalled("9WZDNCRFJBMP", "Microsoft.WindowsStore_8wekyb3d8bbwe") && !(await new AppInstallManager().IsStoreBlockedByPolicyAsync("StoreInstaller", "Microsoft")))
				{
					redirectedToStore = true;
					Dictionary<string, string> queryParams = new Dictionary<string, string>
					{
						{
							"productid",
							_payload?.ProductId
						},
						{
							"ocid",
							_payload?.OptionalCampaignId
						},
						{ "referrer", "psi" },
						{
							"deviceid",
							_payload?.UntrustedData?.WebId
						},
						{
							"sessionid",
							_payload?.UntrustedData?.WebSessionId
						}
					};
					Process.Start(new UriBuilder("ms-windows-store://pdp").AddQueryParams(queryParams).Uri.AbsoluteUri);
				}
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Exception while opening the store", exception_Details, 2256u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "OpenStore");
			}
			if (!redirectedToStore)
			{
				try
				{
					Process.Start("https://apps.microsoft.com/store/detail/" + ProductId + "?ocid=" + OptionalCampaignId + "&referrer=psi");
				}
				catch (Exception exception_Details2)
				{
					_eventLogger.LogException("Exception while launching apps.microsoft.com", exception_Details2, 2267u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "OpenStore");
				}
			}
			AutoCloseWindowWithTelemetry(1612);
		}

		private async void AutoCloseWindowWithTelemetry(int exitCode)
		{
			if (Interlocked.CompareExchange(ref _autoCloseState, 1, 0) == 0)
			{
				MultiInstanceHandler.SetExitCode(exitCode, _payload, _eventLogger, IsAllUsersMode);
				await WaitForSFEdgeTaskAsync();
				await WaitForEntitlementTaskAsync();
				await DrainInstallAsync();
				_asimovLogger.PageAction(PageActionBehavior.WindowAutoClose, new TelemetryContentDetails(ProductId));
				CloseWindow?.Invoke(this, EventArgs.Empty);
			}
		}

		public async Task DrainInstallAsync()
		{
			if (_installer is PackageRetrievalInstaller packageRetrievalInstaller)
			{
				try
				{
					await packageRetrievalInstaller.WaitForCompletionAsync();
				}
				catch (Exception exception_Details)
				{
					_eventLogger.LogException("Exception while draining the install task on exit", exception_Details, 2311u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\InstallViewModel.cs", "DrainInstallAsync");
				}
			}
		}
	}
	public enum InstallViewState
	{
		Loading,
		ReadyToInstall,
		UpdateAvailable,
		Starting,
		InProgress,
		Installed,
		Incompatible,
		RedirectToStore,
		LaunchingApp,
		FailedToLaunch
	}
	internal sealed class MaturityRatingViewModel
	{
		public string Logo { get; set; }

		public string LongName { get; set; }

		public string Name { get; set; }

		public PsiAgeGroup AgeGroup { get; set; }

		public string DescriptorsText { get; set; }

		public string InteractiveElementsText { get; set; }

		public Uri Url { get; set; }

		public int RatingAge { get; set; }

		public static async Task<MaturityRatingViewModel> GetMaturityRatingAsync(StoreEventLogger eventLogger, IDictionary<string, RatingEntryV1> ratings)
		{
			Stopwatch stopwatch = Stopwatch.StartNew();
			eventLogger.LogInformation("Starting maturity rating data request", 66u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\MaturityRatingViewModel.cs", "GetMaturityRatingAsync");
			try
			{
				RatingsService ratingsService = await RatingsService.CreateAsync(StoreEnvironment.Region, StoreEnvironment.Culture);
				eventLogger.LogInformation($"Maturity rating data retrieved in {stopwatch.ElapsedMilliseconds}ms", 70u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\MaturityRatingViewModel.cs", "GetMaturityRatingAsync");
				(RatingBoard Board, Rating Rating) tuple = ratingsService.Get(ratings.Select((KeyValuePair<string, RatingEntryV1> kvp) => kvp.Key + ":" + kvp.Value.Level));
				RatingBoard item = tuple.Board;
				Rating item2 = tuple.Rating;
				RatingEntryV1 ratingEntry = ratings[item.Name];
				RatingBoardLocalizedProperties ratingBoardLocalizedProperties = item.LocalizedProperties[0];
				RatingLocalizedProperties ratingLocalizedProperties = item2.LocalizedProperties[0];
				IEnumerable<string> enumerable = from descriptor in ratingBoardLocalizedProperties.Descriptors
					where ratingEntry.Descriptors?.Contains(descriptor.Key) ?? false
					select descriptor.Descriptor;
				if (!Enum.TryParse<PsiAgeGroup>(ratingEntry.AgeGroup, out var result))
				{
					result = PsiAgeGroup.Undefined;
				}
				return new MaturityRatingViewModel
				{
					Logo = ratingLocalizedProperties.LogoUrl,
					LongName = ratingLocalizedProperties.LongName,
					Name = item2.Name,
					AgeGroup = result,
					RatingAge = item2.Age,
					DescriptorsText = string.Join(", ", enumerable),
					InteractiveElementsText = string.Join(", ", (from interactiveElement in ratingBoardLocalizedProperties.InteractiveElements
						where ratingEntry.Interactives?.Contains(interactiveElement.Key) ?? false
						select interactiveElement.InteractiveElement).Except(enumerable)),
					Url = ratingBoardLocalizedProperties.Url
				};
			}
			catch (Exception exception_Details)
			{
				eventLogger.LogException($"Exception while reading maturity rating data after {stopwatch.ElapsedMilliseconds}ms", exception_Details, 98u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\MaturityRatingViewModel.cs", "GetMaturityRatingAsync");
				return null;
			}
		}

		public static async Task<(bool canInstall, bool canAutoInstall)> VerifyRatingForCurrentUserAsync(StoreEventLogger eventLogger, MaturityRatingViewModel rating)
		{
			if (rating != null)
			{
				string logo = rating.Logo;
				if (logo != null && logo.Length > 0)
				{
					eventLogger.LogInformation("Age rating check: using local age group check", 119u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\MaturityRatingViewModel.cs", "VerifyRatingForCurrentUserAsync");
					if (rating.AgeGroup == PsiAgeGroup.Everyone)
					{
						return (canInstall: true, canAutoInstall: true);
					}
					try
					{
						User user = (await User.FindAllAsync(UserType.LocalUser, UserAuthenticationStatus.LocallyAuthenticated)).FirstOrDefault();
						LegalAgeGroupClassification legalAgeGroupClassification = LegalAgeGroupClassification.Undefined;
						if (user != null)
						{
							legalAgeGroupClassification = await user.GetLegalAgeGroup();
						}
						if (legalAgeGroupClassification == LegalAgeGroupClassification.Undefined)
						{
							return (canInstall: false, canAutoInstall: false);
						}
						PsiAgeGroup psiAgeGroupFromLegalAgeGroup = PsiAgeGroupHelper.GetPsiAgeGroupFromLegalAgeGroup(legalAgeGroupClassification);
						eventLogger.LogInformation($"User age group: {psiAgeGroupFromLegalAgeGroup}", 144u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\MaturityRatingViewModel.cs", "VerifyRatingForCurrentUserAsync");
						eventLogger.LogInformation($"Product age group: {rating.AgeGroup}", 145u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\MaturityRatingViewModel.cs", "VerifyRatingForCurrentUserAsync");
						return (canInstall: psiAgeGroupFromLegalAgeGroup >= rating.AgeGroup, canAutoInstall: false);
					}
					catch (Exception exception_Details)
					{
						eventLogger.LogException("Exception while getting user's maturity rating", exception_Details, 153u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\MaturityRatingViewModel.cs", "VerifyRatingForCurrentUserAsync");
						return (canInstall: false, canAutoInstall: false);
					}
				}
			}
			eventLogger.LogError("Invalid maturity rating", -1, 113u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\ViewModels\\MaturityRatingViewModel.cs", "VerifyRatingForCurrentUserAsync");
			return (canInstall: false, canAutoInstall: false);
		}
	}
}
namespace StoreInstaller.Theming
{
	public static class ApplicationAccentColorManager
	{
		private const double BackgroundBrightnessThresholdValue = 80.0;

		public static Color SystemAccent
		{
			get
			{
				object obj = Application.Current.Resources["SystemAccentColor"];
				if (obj is Color)
				{
					return (Color)obj;
				}
				return Colors.Transparent;
			}
		}

		public static Brush SystemAccentBrush => new SolidColorBrush(SystemAccent);

		public static Color PrimaryAccent
		{
			get
			{
				object obj = Application.Current.Resources["SystemAccentColorPrimary"];
				if (obj is Color)
				{
					return (Color)obj;
				}
				return Colors.Transparent;
			}
		}

		public static Brush PrimaryAccentBrush => new SolidColorBrush(PrimaryAccent);

		public static Color SecondaryAccent
		{
			get
			{
				object obj = Application.Current.Resources["SystemAccentColorSecondary"];
				if (obj is Color)
				{
					return (Color)obj;
				}
				return Colors.Transparent;
			}
		}

		public static Brush SecondaryAccentBrush => new SolidColorBrush(SecondaryAccent);

		public static Color TertiaryAccent
		{
			get
			{
				object obj = Application.Current.Resources["SystemAccentColorTertiary"];
				if (obj is Color)
				{
					return (Color)obj;
				}
				return Colors.Transparent;
			}
		}

		public static Brush TertiaryAccentBrush => new SolidColorBrush(TertiaryAccent);

		public static void Apply(Color systemAccent, ApplicationTheme applicationTheme = ApplicationTheme.Light, bool systemGlassColor = false)
		{
			if (systemGlassColor)
			{
				systemAccent = systemAccent.UpdateBrightness(6f);
			}
			Color primaryAccent;
			Color secondaryAccent;
			Color tertiaryAccent;
			if (applicationTheme == ApplicationTheme.Dark)
			{
				primaryAccent = systemAccent.Update(15f, -12f);
				secondaryAccent = systemAccent.Update(30f, -24f);
				tertiaryAccent = systemAccent.Update(45f, -36f);
			}
			else
			{
				primaryAccent = systemAccent.UpdateBrightness(-5f);
				secondaryAccent = systemAccent.UpdateBrightness(-10f);
				tertiaryAccent = systemAccent.UpdateBrightness(-15f);
			}
			UpdateColorResources(systemAccent, primaryAccent, secondaryAccent, tertiaryAccent);
		}

		public static void Apply(Color systemAccent, Color primaryAccent, Color secondaryAccent, Color tertiaryAccent)
		{
			UpdateColorResources(systemAccent, primaryAccent, secondaryAccent, tertiaryAccent);
		}

		public static void ApplySystemAccent()
		{
			Apply(GetColorizationColor(), ApplicationThemeManager.GetAppTheme());
		}

		public static Color GetColorizationColor()
		{
			return UnsafeNativeMethods.GetDwmColor();
		}

		private static void UpdateColorResources(Color systemAccent, Color primaryAccent, Color secondaryAccent, Color tertiaryAccent)
		{
			if (secondaryAccent.GetBrightness() > 80.0)
			{
				Application.Current.Resources["TextOnAccentFillColorPrimary"] = Color.FromArgb(byte.MaxValue, 0, 0, 0);
				Application.Current.Resources["TextOnAccentFillColorSecondary"] = Color.FromArgb(128, 0, 0, 0);
				Application.Current.Resources["TextOnAccentFillColorDisabled"] = Color.FromArgb(119, 0, 0, 0);
				Application.Current.Resources["TextOnAccentFillColorSelectedText"] = Color.FromArgb(0, 0, 0, 0);
				Application.Current.Resources["AccentTextFillColorDisabled"] = Color.FromArgb(93, 0, 0, 0);
			}
			else
			{
				Application.Current.Resources["TextOnAccentFillColorPrimary"] = Color.FromArgb(byte.MaxValue, byte.MaxValue, byte.MaxValue, byte.MaxValue);
				Application.Current.Resources["TextOnAccentFillColorSecondary"] = Color.FromArgb(128, byte.MaxValue, byte.MaxValue, byte.MaxValue);
				Application.Current.Resources["TextOnAccentFillColorDisabled"] = Color.FromArgb(135, byte.MaxValue, byte.MaxValue, byte.MaxValue);
				Application.Current.Resources["TextOnAccentFillColorSelectedText"] = Color.FromArgb(byte.MaxValue, byte.MaxValue, byte.MaxValue, byte.MaxValue);
				Application.Current.Resources["AccentTextFillColorDisabled"] = Color.FromArgb(93, byte.MaxValue, byte.MaxValue, byte.MaxValue);
			}
			Application.Current.Resources["SystemAccentColor"] = systemAccent;
			Application.Current.Resources["SystemAccentColorPrimary"] = primaryAccent;
			Application.Current.Resources["SystemAccentColorSecondary"] = secondaryAccent;
			Application.Current.Resources["SystemAccentColorTertiary"] = tertiaryAccent;
			Application.Current.Resources["SystemAccentBrush"] = secondaryAccent.ToBrush();
			Application.Current.Resources["SystemFillColorAttentionBrush"] = secondaryAccent.ToBrush();
			Application.Current.Resources["AccentTextFillColorPrimaryBrush"] = tertiaryAccent.ToBrush();
			Application.Current.Resources["AccentTextFillColorSecondaryBrush"] = tertiaryAccent.ToBrush();
			Application.Current.Resources["AccentTextFillColorTertiaryBrush"] = secondaryAccent.ToBrush();
			Application.Current.Resources["AccentFillColorSelectedTextBackgroundBrush"] = systemAccent.ToBrush();
			Application.Current.Resources["AccentFillColorDefaultBrush"] = secondaryAccent.ToBrush();
			Application.Current.Resources["AccentFillColorSecondaryBrush"] = secondaryAccent.ToBrush(0.9);
			Application.Current.Resources["AccentFillColorTertiaryBrush"] = secondaryAccent.ToBrush(0.8);
		}
	}
	public enum ApplicationTheme
	{
		Unknown,
		Dark,
		Light,
		HighContrast
	}
	public delegate void ThemeChangedEvent(ApplicationTheme currentApplicationTheme, Color systemAccent);
	public static class ApplicationThemeManager
	{
		private static ApplicationTheme _cachedApplicationTheme;

		internal const string LibraryNamespace = "resources/theme/";

		public static event ThemeChangedEvent? Changed;

		public static bool IsHighContrast()
		{
			return _cachedApplicationTheme == ApplicationTheme.HighContrast;
		}

		public static bool IsSystemHighContrast()
		{
			return SystemThemeManager.HighContrast;
		}

		public static void Apply(ApplicationTheme applicationTheme, WindowBackdropType backgroundEffect = WindowBackdropType.Mica, bool updateAccent = true, bool forceBackground = false)
		{
			if (updateAccent)
			{
				ApplicationAccentColorManager.Apply(ApplicationAccentColorManager.GetColorizationColor(), applicationTheme);
			}
			if (applicationTheme == ApplicationTheme.Unknown)
			{
				return;
			}
			string themeName = "Light";
			switch (applicationTheme)
			{
			case ApplicationTheme.Dark:
				themeName = "Dark";
				break;
			case ApplicationTheme.HighContrast:
				themeName = GetSystemTheme() switch
				{
					SystemTheme.HC1 => "HC1", 
					SystemTheme.HC2 => "HC2", 
					SystemTheme.HCBlack => "HCBlack", 
					_ => "HCWhite", 
				};
				break;
			}
			if (UpdateThemeDictionary(Application.Current.Resources.MergedDictionaries, themeName))
			{
				SystemThemeManager.UpdateSystemThemeCache();
				_cachedApplicationTheme = applicationTheme;
				Changed?.Invoke(applicationTheme, ApplicationAccentColorManager.SystemAccent);
				Window mainWindow = Application.Current.MainWindow;
				if (mainWindow != null)
				{
					WindowBackgroundManager.UpdateBackground(mainWindow, applicationTheme, backgroundEffect, forceBackground);
				}
			}
		}

		public static void Apply(FrameworkElement frameworkElement)
		{
			if (frameworkElement == null)
			{
				return;
			}
			ResourceDictionary[] array = frameworkElement.Resources.MergedDictionaries.Where((ResourceDictionary e) => e is CompressedThemeDictionary || (e.Source?.ToString().ToLower().Contains("resources/theme/") ?? false)).ToArray();
			foreach (ResourceDictionary mergedDictionary in Application.Current.Resources.MergedDictionaries)
			{
				frameworkElement.Resources.MergedDictionaries.Add(mergedDictionary);
			}
			ResourceDictionary[] array2 = array;
			foreach (ResourceDictionary item in array2)
			{
				frameworkElement.Resources.MergedDictionaries.Remove(item);
			}
			foreach (DictionaryEntry resource in Application.Current.Resources)
			{
				frameworkElement.Resources[resource.Key] = resource.Value;
			}
		}

		public static void ApplySystemTheme()
		{
			ApplySystemTheme(updateAccent: true);
		}

		public static void ApplySystemTheme(bool updateAccent)
		{
			SystemThemeManager.UpdateSystemThemeCache();
			SystemTheme systemTheme = GetSystemTheme();
			ApplicationTheme applicationTheme = ApplicationTheme.Light;
			if ((systemTheme == SystemTheme.Dark || (uint)(systemTheme - 7) <= 1u) ? true : false)
			{
				applicationTheme = ApplicationTheme.Dark;
			}
			else if ((uint)(systemTheme - 3) <= 3u)
			{
				applicationTheme = ApplicationTheme.HighContrast;
			}
			Apply(applicationTheme, WindowBackdropType.Mica, updateAccent);
		}

		public static ApplicationTheme GetAppTheme()
		{
			if (_cachedApplicationTheme == ApplicationTheme.Unknown)
			{
				FetchApplicationTheme();
			}
			return _cachedApplicationTheme;
		}

		public static SystemTheme GetSystemTheme()
		{
			return SystemThemeManager.GetCachedSystemTheme();
		}

		public static bool IsAppMatchesSystem()
		{
			ApplicationTheme appTheme = GetAppTheme();
			SystemTheme systemTheme = GetSystemTheme();
			int result;
			switch (appTheme)
			{
			case ApplicationTheme.Dark:
				return (systemTheme == SystemTheme.Dark || (uint)(systemTheme - 7) <= 1u) ? true : false;
			case ApplicationTheme.Light:
				return (systemTheme == SystemTheme.Light || (uint)(systemTheme - 9) <= 1u) ? true : false;
			case ApplicationTheme.HighContrast:
				result = (SystemThemeManager.HighContrast ? 1 : 0);
				break;
			default:
				result = 0;
				break;
			}
			return (byte)result != 0;
		}

		public static bool IsMatchedDark()
		{
			ApplicationTheme appTheme = GetAppTheme();
			SystemTheme systemTheme = GetSystemTheme();
			if (appTheme != ApplicationTheme.Dark)
			{
				return false;
			}
			if (systemTheme == SystemTheme.Dark || (uint)(systemTheme - 7) <= 1u)
			{
				return true;
			}
			return false;
		}

		public static bool IsMatchedLight()
		{
			ApplicationTheme appTheme = GetAppTheme();
			SystemTheme systemTheme = GetSystemTheme();
			if (appTheme != ApplicationTheme.Light)
			{
				return false;
			}
			if (systemTheme == SystemTheme.Light || (uint)(systemTheme - 9) <= 1u)
			{
				return true;
			}
			return false;
		}

		private static void FetchApplicationTheme()
		{
			CompressedThemeDictionary compressedThemeDictionary = FindThemeDictionary(Application.Current.Resources.MergedDictionaries);
			if (compressedThemeDictionary != null)
			{
				if (compressedThemeDictionary.ThemeName.Equals("Light", StringComparison.OrdinalIgnoreCase))
				{
					_cachedApplicationTheme = ApplicationTheme.Light;
				}
				else if (compressedThemeDictionary.ThemeName.Equals("Dark", StringComparison.OrdinalIgnoreCase))
				{
					_cachedApplicationTheme = ApplicationTheme.Dark;
				}
				else
				{
					_cachedApplicationTheme = ApplicationTheme.HighContrast;
				}
			}
		}

		private static CompressedThemeDictionary? FindThemeDictionary(Collection<ResourceDictionary> dictionaries)
		{
			foreach (ResourceDictionary dictionary in dictionaries)
			{
				if (dictionary is CompressedThemeDictionary result)
				{
					return result;
				}
				CompressedThemeDictionary compressedThemeDictionary = FindThemeDictionary(dictionary.MergedDictionaries);
				if (compressedThemeDictionary != null)
				{
					return compressedThemeDictionary;
				}
			}
			return null;
		}

		private static bool UpdateThemeDictionary(Collection<ResourceDictionary> dictionaries, string themeName)
		{
			for (int i = 0; i < dictionaries.Count; i++)
			{
				if (dictionaries[i] is CompressedThemeDictionary)
				{
					dictionaries[i] = new CompressedThemeDictionary(themeName);
					return true;
				}
				if (UpdateThemeDictionary(dictionaries[i].MergedDictionaries, themeName))
				{
					return true;
				}
			}
			return false;
		}
	}
	public static class ColorExtensions
	{
		private static readonly float _byteMax = 255f;

		public static SolidColorBrush ToBrush(this Color color)
		{
			return new SolidColorBrush(color);
		}

		public static SolidColorBrush ToBrush(this Color color, double opacity)
		{
			return new SolidColorBrush
			{
				Color = color,
				Opacity = opacity
			};
		}

		public static double GetBrightness(this Color color)
		{
			return color.ToHsv().Value;
		}

		public static Color UpdateBrightness(this Color color, float factor)
		{
			if (factor > 100f || factor < -100f)
			{
				throw new ArgumentOutOfRangeException("factor");
			}
			var (hue, saturation, num) = color.ToHsv();
			var (value, value2, value3) = FromHsvToRgb(hue, saturation, ToPercentage(num + factor));
			return Color.FromArgb(color.A, ToColorByte(value), ToColorByte(value2), ToColorByte(value3));
		}

		public static Color Update(this Color color, float brightnessFactor, float saturationFactor = 0f, float luminanceFactor = 0f)
		{
			if (brightnessFactor > 100f || brightnessFactor < -100f)
			{
				throw new ArgumentOutOfRangeException("brightnessFactor");
			}
			if (saturationFactor > 100f || saturationFactor < -100f)
			{
				throw new ArgumentOutOfRangeException("saturationFactor");
			}
			if (luminanceFactor > 100f || luminanceFactor < -100f)
			{
				throw new ArgumentOutOfRangeException("luminanceFactor");
			}
			float num;
			float num2;
			float hue;
			(hue, num, num2) = color.ToHsv();
			int value;
			int value2;
			int value3;
			(value, value2, value3) = FromHsvToRgb(hue, ToPercentage(num + saturationFactor), ToPercentage(num2 + brightnessFactor));
			if (luminanceFactor == 0f)
			{
				return Color.FromArgb(color.A, ToColorByte(value), ToColorByte(value2), ToColorByte(value3));
			}
			float saturation;
			float num3;
			(hue, saturation, num3) = Color.FromArgb(color.A, ToColorByte(value), ToColorByte(value2), ToColorByte(value3)).ToHsl();
			(value, value2, value3) = FromHslToRgb(hue, saturation, ToPercentage(num3 + luminanceFactor));
			return Color.FromArgb(color.A, ToColorByte(value), ToColorByte(value2), ToColorByte(value3));
		}

		public static (float Hue, float Saturation, float Lightness) ToHsl(this Color color)
		{
			int r = color.R;
			int g = color.G;
			int b = color.B;
			int num = Math.Max(r, Math.Max(g, b));
			int num2 = Math.Min(r, Math.Min(g, b));
			float num3 = (float)(num - num2) / _byteMax;
			if (num <= 0)
			{
				return (Hue: 0f, Saturation: 0f, Lightness: 0f);
			}
			float num4 = 0f;
			float num5 = (float)(num + num2) / _byteMax / 2f;
			if ((double)num3 <= 0.0)
			{
				return (Hue: 0f, Saturation: num4 * 100f, Lightness: num5 * 100f);
			}
			num4 = num3 / ((float)num / _byteMax);
			float num6;
			if (num == r)
			{
				num6 = (float)(g - b) / _byteMax / num3;
			}
			else
			{
				num6 = ((num != g) ? (4f + (float)(r - g) / _byteMax / num3) : (2f + (float)(b - r) / _byteMax / num3));
			}
			if (num6 < 0f)
			{
				num6 += 360f;
			}
			return (Hue: num6 * 60f, Saturation: num4 * 100f, Lightness: num5 * 100f);
		}

		public static (float Hue, float Saturation, float Value) ToHsv(this Color color)
		{
			int r = color.R;
			int g = color.G;
			int b = color.B;
			int num = Math.Max(r, Math.Max(g, b));
			int num2 = Math.Min(r, Math.Min(g, b));
			float num3 = (float)(num - num2) / _byteMax;
			if (num <= 0)
			{
				return (Hue: 0f, Saturation: 0f, Value: 0f);
			}
			float num4 = num3 / ((float)num / _byteMax);
			float num5 = (float)num / _byteMax;
			if ((double)num3 <= 0.0)
			{
				return (Hue: 0f, Saturation: num4 * 100f, Value: num5 * 100f);
			}
			float num6;
			if (num == r)
			{
				num6 = (float)(g - b) / _byteMax / num3;
			}
			else
			{
				num6 = ((num != g) ? (4f + (float)(r - g) / _byteMax / num3) : (2f + (float)(b - r) / _byteMax / num3));
			}
			if (num6 < 0f)
			{
				num6 += 360f;
			}
			return (Hue: num6 * 60f, Saturation: num4 * 100f, Value: num5 * 100f);
		}

		public static (int R, int G, int B) FromHslToRgb(float hue, float saturation, float lightness)
		{
			if (AlmostEquals(saturation, 0f, 0.01f))
			{
				int num = (int)(lightness * _byteMax);
				return (R: num, G: num, B: num);
			}
			lightness /= 100f;
			saturation /= 100f;
			float num2 = hue / 360f;
			return (R: CalcHslChannel(num2 + 1f / 3f, saturation, lightness), G: CalcHslChannel(num2, saturation, lightness), B: CalcHslChannel(num2 - 1f / 3f, saturation, lightness));
		}

		public static (int R, int G, int B) FromHsvToRgb(float hue, float saturation, float brightness)
		{
			int item = 0;
			int item2 = 0;
			int item3 = 0;
			if (AlmostEquals(saturation, 0f, 0.01f))
			{
				item = (item2 = (item3 = (int)(brightness / 100f * _byteMax + 0.5f)));
				return (R: item, G: item2, B: item3);
			}
			hue /= 360f;
			brightness /= 100f;
			saturation /= 100f;
			float num = (hue - (float)Math.Floor(hue)) * 6f;
			float num2 = num - (float)Math.Floor(num);
			float num3 = brightness * (1f - saturation);
			float num4 = brightness * (1f - saturation * num2);
			float num5 = brightness * (1f - saturation * (1f - num2));
			switch ((int)num)
			{
			case 0:
				item = (int)(brightness * 255f + 0.5f);
				item2 = (int)(num5 * 255f + 0.5f);
				item3 = (int)(num3 * 255f + 0.5f);
				break;
			case 1:
				item = (int)(num4 * 255f + 0.5f);
				item2 = (int)(brightness * 255f + 0.5f);
				item3 = (int)(num3 * 255f + 0.5f);
				break;
			case 2:
				item = (int)(num3 * 255f + 0.5f);
				item2 = (int)(brightness * 255f + 0.5f);
				item3 = (int)(num5 * 255f + 0.5f);
				break;
			case 3:
				item = (int)(num3 * 255f + 0.5f);
				item2 = (int)(num4 * 255f + 0.5f);
				item3 = (int)(brightness * 255f + 0.5f);
				break;
			case 4:
				item = (int)(num5 * 255f + 0.5f);
				item2 = (int)(num3 * 255f + 0.5f);
				item3 = (int)(brightness * 255f + 0.5f);
				break;
			case 5:
				item = (int)(brightness * 255f + 0.5f);
				item2 = (int)(num3 * 255f + 0.5f);
				item3 = (int)(num4 * 255f + 0.5f);
				break;
			}
			return (R: item, G: item2, B: item3);
		}

		private static int CalcHslChannel(float color, float saturation, float lightness)
		{
			if (color > 1f)
			{
				color--;
			}
			if (color < 0f)
			{
				color++;
			}
			float num = ((!(lightness < 0.5f)) ? (lightness + saturation - lightness * saturation) : (lightness * (1f + saturation)));
			float num2 = 2f * lightness - num;
			if (color * 6f < 1f)
			{
				return (int)((num2 + (num - num2) * 6f * color) * _byteMax);
			}
			if (color * 2f < 1f)
			{
				return (int)(num * _byteMax);
			}
			if (color * 3f < 2f)
			{
				return (int)((num2 + (num - num2) * (2f / 3f - color) * 6f) * _byteMax);
			}
			return (int)(num2 * _byteMax);
		}

		private static bool AlmostEquals(float numberOne, float numberTwo, float precision = 0f)
		{
			if (precision <= 0f)
			{
				precision = float.Epsilon;
			}
			if (numberOne >= numberTwo - precision)
			{
				return numberOne <= numberTwo + precision;
			}
			return false;
		}

		private static float ToPercentage(float value)
		{
			if (!(value > 100f))
			{
				if (value < 0f)
				{
					return 0f;
				}
				return value;
			}
			return 100f;
		}

		private static byte ToColorByte(int value)
		{
			if (value > 255)
			{
				value = 255;
			}
			else if (value < 0)
			{
				value = 0;
			}
			return Convert.ToByte(value);
		}
	}
	public sealed class CompressedResourceDictionary : ResourceDictionary
	{
		private const string ResourceName = "StoreInstaller.Resources.BaseResources.bin";

		public CompressedResourceDictionary()
		{
			using Stream stream = typeof(CompressedResourceDictionary).Assembly.GetManifestResourceStream("StoreInstaller.Resources.BaseResources.bin") ?? throw new InvalidDataException("Missing embedded resource 'StoreInstaller.Resources.BaseResources.bin'.");
			using DeflateStream stream2 = new DeflateStream(stream, CompressionMode.Decompress);
			MergedDictionaries.Add((ResourceDictionary)XamlReader.Load((Stream)stream2));
		}
	}
	public sealed class CompressedThemeDictionary : ResourceDictionary
	{
		private const int ResourceFormatMagic = 844387152;

		private const string ResourceName = "StoreInstaller.Resources.ThemeResources.bin";

		private string _themeName;

		public string ThemeName
		{
			get
			{
				return _themeName;
			}
			set
			{
				if (!string.Equals(_themeName, value, StringComparison.Ordinal))
				{
					ResourceDictionary item = Load(value);
					MergedDictionaries.Clear();
					MergedDictionaries.Add(item);
					_themeName = value;
				}
			}
		}

		public CompressedThemeDictionary()
		{
		}

		internal CompressedThemeDictionary(string themeName)
		{
			ThemeName = themeName;
		}

		private static ResourceDictionary Load(string themeName)
		{
			using Stream stream = typeof(CompressedThemeDictionary).Assembly.GetManifestResourceStream("StoreInstaller.Resources.ThemeResources.bin") ?? throw new InvalidDataException("Missing embedded resource 'StoreInstaller.Resources.ThemeResources.bin'.");
			using BinaryReader binaryReader = new BinaryReader(stream, Encoding.UTF8, leaveOpen: false);
			if (binaryReader.ReadInt32() != 844387152)
			{
				throw new InvalidDataException("The embedded theme resource pack has an unsupported format.");
			}
			int num = binaryReader.ReadInt32();
			for (int i = 0; i < num; i++)
			{
				string text = binaryReader.ReadString();
				int num2 = binaryReader.ReadInt32();
				if (num2 < 0 || num2 > stream.Length - stream.Position)
				{
					throw new InvalidDataException("The embedded theme resource pack is corrupt.");
				}
				if (!text.Equals(themeName, StringComparison.OrdinalIgnoreCase))
				{
					stream.Seek(num2, SeekOrigin.Current);
					continue;
				}
				using MemoryStream stream2 = new MemoryStream(binaryReader.ReadBytes(num2), writable: false);
				using DeflateStream stream3 = new DeflateStream(stream2, CompressionMode.Decompress);
				return (ResourceDictionary)XamlReader.Load((Stream)stream3);
			}
			throw new InvalidDataException("The embedded theme resource pack does not contain theme '" + themeName + "'.");
		}
	}
	public readonly struct DisplayDpi(int dpiX, int dpiY)
	{
		public double DpiScaleX { get; } = (double)dpiX / 96.0;

		public double DpiScaleY { get; } = (double)dpiY / 96.0;
	}
	internal static class DpiHelper
	{
		internal const int DefaultDpi = 96;

		public static DisplayDpi GetSystemDpi()
		{
			PropertyInfo property = typeof(SystemParameters).GetProperty("DpiX", BindingFlags.Static | BindingFlags.NonPublic);
			if (property == null)
			{
				return new DisplayDpi(96, 96);
			}
			PropertyInfo property2 = typeof(SystemParameters).GetProperty("Dpi", BindingFlags.Static | BindingFlags.NonPublic);
			if (property2 == null)
			{
				return new DisplayDpi(96, 96);
			}
			return new DisplayDpi((int)property.GetValue(null, null), (int)property2.GetValue(null, null));
		}
	}
	internal static class Dwmapi
	{
		[Flags]
		public enum DWMWINDOWATTRIBUTE
		{
			DWMWA_NCRENDERING_ENABLED = 1,
			DWMWA_NCRENDERING_POLICY = 2,
			DWMWA_TRANSITIONS_FORCEDISABLED = DWMWA_NCRENDERING_ENABLED | DWMWA_NCRENDERING_POLICY,
			DWMWA_ALLOW_NCPAINT = 4,
			DWMWA_CAPTION_BUTTON_BOUNDS = DWMWA_NCRENDERING_ENABLED | DWMWA_ALLOW_NCPAINT,
			DWMWA_NONCLIENT_RTL_LAYOUT = DWMWA_NCRENDERING_POLICY | DWMWA_ALLOW_NCPAINT,
			DWMWA_FORCE_ICONIC_REPRESENTATION = DWMWA_TRANSITIONS_FORCEDISABLED | DWMWA_ALLOW_NCPAINT,
			DWMWA_FLIP3D_POLICY = 8,
			DWMWA_EXTENDED_FRAME_BOUNDS = DWMWA_NCRENDERING_ENABLED | DWMWA_FLIP3D_POLICY,
			DWMWA_HAS_ICONIC_BITMAP = DWMWA_NCRENDERING_POLICY | DWMWA_FLIP3D_POLICY,
			DWMWA_DISALLOW_PEEK = DWMWA_TRANSITIONS_FORCEDISABLED | DWMWA_FLIP3D_POLICY,
			DWMWA_EXCLUDED_FROM_PEEK = DWMWA_ALLOW_NCPAINT | DWMWA_FLIP3D_POLICY,
			DWMWA_CLOAK = DWMWA_CAPTION_BUTTON_BOUNDS | DWMWA_FLIP3D_POLICY,
			DWMWA_CLOAKED = DWMWA_NONCLIENT_RTL_LAYOUT | DWMWA_FLIP3D_POLICY,
			DWMWA_FREEZE_REPRESENTATION = DWMWA_FORCE_ICONIC_REPRESENTATION | DWMWA_FLIP3D_POLICY,
			DWMWA_PASSIVE_UPDATE_MODE = 0x10,
			DWMWA_USE_HOSTBACKDROPBRUSH = DWMWA_NCRENDERING_ENABLED | DWMWA_PASSIVE_UPDATE_MODE,
			DMWA_USE_IMMERSIVE_DARK_MODE_OLD = DWMWA_TRANSITIONS_FORCEDISABLED | DWMWA_PASSIVE_UPDATE_MODE,
			DWMWA_USE_IMMERSIVE_DARK_MODE = DWMWA_ALLOW_NCPAINT | DWMWA_PASSIVE_UPDATE_MODE,
			DWMWA_WINDOW_CORNER_PREFERENCE = 0x21,
			DWMWA_BORDER_COLOR = 0x22,
			DWMWA_CAPTION_COLOR = 0x23,
			DWMWA_TEXT_COLOR = 0x24,
			DWMWA_VISIBLE_FRAME_BORDER_THICKNESS = 0x25,
			DWMWA_SYSTEMBACKDROP_TYPE = 0x26,
			DWMWA_MICA_EFFECT = 0x405
		}

		public struct DWMCOLORIZATIONPARAMS
		{
			public uint clrColor;

			public uint clrAfterGlow;

			public uint nIntensity;

			public uint clrAfterGlowBalance;

			public uint clrBlurBalance;

			public uint clrGlassReflectionIntensity;

			public bool fOpaque;
		}

		[Flags]
		public enum DWMSBT : uint
		{
			DWMSBT_AUTO = 0u,
			DWMSBT_DISABLE = 1u,
			DWMSBT_MAINWINDOW = 2u,
			DWMSBT_TRANSIENTWINDOW = DWMSBT_DISABLE | DWMSBT_MAINWINDOW,
			DWMSBT_TABBEDWINDOW = 4u
		}

		public const int DMWA_USE_IMMERSIVE_DARK_MODE_OLD = 19;

		public const int DWMWA_USE_IMMERSIVE_DARK_MODE = 20;

		[DllImport("Dwmapi")]
		public static extern int DwmSetWindowAttribute(IntPtr hWnd, int dwAttribute, ref int pvAttribute, int cbAttribute);

		[DllImport("Dwmapi", CharSet = CharSet.Unicode, EntryPoint = "#127", PreserveSig = false)]
		public static extern void DwmGetColorizationParameters(out DWMCOLORIZATIONPARAMS dwParameters);
	}
	public enum SystemTheme
	{
		Unknown,
		Light,
		Dark,
		HCWhite,
		HCBlack,
		HC1,
		HC2,
		Glow,
		CapturedMotion,
		Sunrise,
		Flow
	}
	public static class SystemThemeManager
	{
		private static SystemTheme _cachedTheme;

		public static Color GlassColor => SystemParameters.WindowGlassColor;

		public static bool HighContrast => SystemParameters.HighContrast;

		public static SystemTheme GetCachedSystemTheme()
		{
			if (_cachedTheme != SystemTheme.Unknown)
			{
				return _cachedTheme;
			}
			UpdateSystemThemeCache();
			return _cachedTheme;
		}

		public static void UpdateSystemThemeCache()
		{
			_cachedTheme = GetCurrentSystemTheme();
		}

		private static SystemTheme GetCurrentSystemTheme()
		{
			string text = (Registry.GetValue("HKEY_CURRENT_USER\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Themes", "CurrentTheme", "aero.theme") as string) ?? string.Empty;
			if (!string.IsNullOrEmpty(text))
			{
				text = text.ToLower().Trim();
				if (text.Contains("basic.theme"))
				{
					return SystemTheme.Light;
				}
				if (text.Contains("aero.theme"))
				{
					return SystemTheme.Light;
				}
				if (text.Contains("dark.theme"))
				{
					return SystemTheme.Dark;
				}
				if (text.Contains("hcblack.theme"))
				{
					return SystemTheme.HCBlack;
				}
				if (text.Contains("hcwhite.theme"))
				{
					return SystemTheme.HCWhite;
				}
				if (text.Contains("hc1.theme"))
				{
					return SystemTheme.HC1;
				}
				if (text.Contains("hc2.theme"))
				{
					return SystemTheme.HC2;
				}
				if (text.Contains("themea.theme"))
				{
					return SystemTheme.Glow;
				}
				if (text.Contains("themeb.theme"))
				{
					return SystemTheme.CapturedMotion;
				}
				if (text.Contains("themec.theme"))
				{
					return SystemTheme.Sunrise;
				}
				if (text.Contains("themed.theme"))
				{
					return SystemTheme.Flow;
				}
			}
			object value = Registry.GetValue("HKEY_CURRENT_USER\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Themes\\Personalize", "AppsUseLightTheme", 1);
			if (value is int && (int)value == 0)
			{
				return SystemTheme.Dark;
			}
			if (value is int && (int)value == 1)
			{
				return SystemTheme.Light;
			}
			object obj = Registry.GetValue("HKEY_CURRENT_USER\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Themes\\Personalize", "SystemUsesLightTheme", 1) ?? ((object)1);
			if (!(obj is int) || (int)obj != 0)
			{
				return SystemTheme.Light;
			}
			return SystemTheme.Dark;
		}
	}
	public static class UnsafeNativeMethods
	{
		public static bool RemoveWindowDarkMode(Window? window)
		{
			if (GetHandle(window, out var windowHandle))
			{
				return RemoveWindowDarkMode(windowHandle);
			}
			return false;
		}

		public static bool RemoveWindowDarkMode(IntPtr handle)
		{
			if (handle == IntPtr.Zero)
			{
				return false;
			}
			if (!User32.IsWindow(handle))
			{
				return false;
			}
			int pvAttribute = 0;
			Dwmapi.DWMWINDOWATTRIBUTE dwAttribute = Dwmapi.DWMWINDOWATTRIBUTE.DWMWA_USE_IMMERSIVE_DARK_MODE;
			if (!Utilities.IsOSWindows11Insider1OrNewer)
			{
				dwAttribute = Dwmapi.DWMWINDOWATTRIBUTE.DMWA_USE_IMMERSIVE_DARK_MODE_OLD;
			}
			Dwmapi.DwmSetWindowAttribute(handle, (int)dwAttribute, ref pvAttribute, Marshal.SizeOf(typeof(int)));
			return true;
		}

		public static bool ApplyWindowDarkMode(Window? window)
		{
			if (GetHandle(window, out var windowHandle))
			{
				return ApplyWindowDarkMode(windowHandle);
			}
			return false;
		}

		public static bool ApplyWindowDarkMode(IntPtr handle)
		{
			if (handle == IntPtr.Zero)
			{
				return false;
			}
			if (!User32.IsWindow(handle))
			{
				return false;
			}
			int pvAttribute = 1;
			Dwmapi.DWMWINDOWATTRIBUTE dwAttribute = Dwmapi.DWMWINDOWATTRIBUTE.DWMWA_USE_IMMERSIVE_DARK_MODE;
			if (!Utilities.IsOSWindows11Insider1OrNewer)
			{
				dwAttribute = Dwmapi.DWMWINDOWATTRIBUTE.DMWA_USE_IMMERSIVE_DARK_MODE_OLD;
			}
			Dwmapi.DwmSetWindowAttribute(handle, (int)dwAttribute, ref pvAttribute, Marshal.SizeOf(typeof(int)));
			return true;
		}

		public static Color GetDwmColor()
		{
			try
			{
				Dwmapi.DwmGetColorizationParameters(out var dwParameters);
				byte[] bytes = BitConverter.GetBytes(dwParameters.clrColor);
				return Color.FromArgb(byte.MaxValue, bytes[2], bytes[1], bytes[0]);
			}
			catch
			{
				object value = Registry.GetValue("HKEY_CURRENT_USER\\Software\\Microsoft\\Windows\\DWM", "ColorizationColor", null);
				if (value != null)
				{
					try
					{
						byte[] bytes2 = BitConverter.GetBytes((uint)(int)value);
						return Color.FromArgb(byte.MaxValue, bytes2[2], bytes2[1], bytes2[0]);
					}
					catch
					{
					}
				}
			}
			return GetDefaultWindowsAccentColor();
		}

		public static bool RemoveWindowCaption(Window window)
		{
			if (window == null)
			{
				return false;
			}
			return RemoveWindowCaption(new WindowInteropHelper(window).Handle);
		}

		public static bool RemoveWindowCaption(IntPtr hWnd)
		{
			if (hWnd == IntPtr.Zero)
			{
				return false;
			}
			if (!User32.IsWindow(hWnd))
			{
				return false;
			}
			UxTheme.WTA_OPTIONS pvAttribute = new UxTheme.WTA_OPTIONS
			{
				dwFlags = UxTheme.WTNCA.NODRAWCAPTION,
				dwMask = UxTheme.WTNCA.VALIDBITS
			};
			UxTheme.SetWindowThemeAttribute(hWnd, UxTheme.WINDOWTHEMEATTRIBUTETYPE.WTA_NONCLIENT, ref pvAttribute, (uint)Marshal.SizeOf(typeof(UxTheme.WTA_OPTIONS)));
			return true;
		}

		public static bool IsValidWindow(IntPtr hWnd)
		{
			return User32.IsWindow(hWnd);
		}

		private static bool GetHandle(Window? window, out IntPtr windowHandle)
		{
			if (window == null)
			{
				windowHandle = IntPtr.Zero;
				return false;
			}
			windowHandle = new WindowInteropHelper(window).Handle;
			return windowHandle != IntPtr.Zero;
		}

		private static Color GetDefaultWindowsAccentColor()
		{
			return Color.FromArgb(byte.MaxValue, 0, 120, 215);
		}
	}
	internal static class User32
	{
		public enum WM
		{
			NULL = 0,
			CREATE = 1,
			DESTROY = 2,
			MOVE = 3,
			SIZE = 5,
			ACTIVATE = 6,
			SETFOCUS = 7,
			KILLFOCUS = 8,
			ENABLE = 10,
			SETREDRAW = 11,
			SETTEXT = 12,
			GETTEXT = 13,
			GETTEXTLENGTH = 14,
			PAINT = 15,
			CLOSE = 16,
			QUERYENDSESSION = 17,
			QUIT = 18,
			QUERYOPEN = 19,
			ERASEBKGND = 20,
			SYSCOLORCHANGE = 21,
			SHOWWINDOW = 24,
			CTLCOLOR = 25,
			WININICHANGE = 26,
			SETTINGCHANGE = WININICHANGE,
			ACTIVATEAPP = 28,
			SETCURSOR = 32,
			MOUSEACTIVATE = 33,
			CHILDACTIVATE = 34,
			QUEUESYNC = 35,
			GETMINMAXINFO = 36,
			WINDOWPOSCHANGING = 70,
			WINDOWPOSCHANGED = 71,
			CONTEXTMENU = 123,
			STYLECHANGING = 124,
			STYLECHANGED = 125,
			DISPLAYCHANGE = 126,
			GETICON = 127,
			SETICON = 128,
			NCCREATE = 129,
			NCDESTROY = 130,
			NCCALCSIZE = 131,
			NCHITTEST = 132,
			NCPAINT = 133,
			NCACTIVATE = 134,
			GETDLGCODE = 135,
			SYNCPAINT = 136,
			NCMOUSEMOVE = 160,
			NCLBUTTONDOWN = 161,
			NCLBUTTONUP = 162,
			NCLBUTTONDBLCLK = 163,
			NCRBUTTONDOWN = 164,
			NCRBUTTONUP = 165,
			NCRBUTTONDBLCLK = 166,
			NCMBUTTONDOWN = 167,
			NCMBUTTONUP = 168,
			NCMBUTTONDBLCLK = 169,
			SYSKEYDOWN = 260,
			SYSKEYUP = 261,
			SYSCHAR = 262,
			SYSDEADCHAR = 263,
			COMMAND = 273,
			SYSCOMMAND = 274,
			MOUSEMOVE = 512,
			LBUTTONDOWN = 513,
			LBUTTONUP = 514,
			LBUTTONDBLCLK = 515,
			RBUTTONDOWN = 516,
			RBUTTONUP = 517,
			RBUTTONDBLCLK = 518,
			MBUTTONDOWN = 519,
			MBUTTONUP = 520,
			MBUTTONDBLCLK = 521,
			MOUSEWHEEL = 522,
			XBUTTONDOWN = 523,
			XBUTTONUP = 524,
			XBUTTONDBLCLK = 525,
			MOUSEHWHEEL = 526,
			PARENTNOTIFY = 528,
			CAPTURECHANGED = 533,
			POWERBROADCAST = 536,
			DEVICECHANGE = 537,
			ENTERSIZEMOVE = 561,
			EXITSIZEMOVE = 562,
			IME_SETCONTEXT = 641,
			IME_NOTIFY = 642,
			IME_CONTROL = 643,
			IME_COMPOSITIONFULL = 644,
			IME_SELECT = 645,
			IME_CHAR = 646,
			IME_REQUEST = 648,
			IME_KEYDOWN = 656,
			IME_KEYUP = 657,
			NCMOUSELEAVE = 674,
			TABLET_DEFBASE = 704,
			TABLET_ADDED = 712,
			TABLET_DELETED = 713,
			TABLET_FLICK = 715,
			TABLET_QUERYSYSTEMGESTURESTATUS = 716,
			CUT = 768,
			COPY = 769,
			PASTE = 770,
			CLEAR = 771,
			UNDO = 772,
			RENDERFORMAT = 773,
			RENDERALLFORMATS = 774,
			DESTROYCLIPBOARD = 775,
			DRAWCLIPBOARD = 776,
			PAINTCLIPBOARD = 777,
			VSCROLLCLIPBOARD = 778,
			SIZECLIPBOARD = 779,
			ASKCBFORMATNAME = 780,
			CHANGECBCHAIN = 781,
			HSCROLLCLIPBOARD = 782,
			QUERYNEWPALETTE = 783,
			PALETTEISCHANGING = 784,
			PALETTECHANGED = 785,
			HOTKEY = 786,
			PRINT = 791,
			PRINTCLIENT = 792,
			APPCOMMAND = 793,
			THEMECHANGED = 794,
			DWMCOMPOSITIONCHANGED = 798,
			DWMNCRENDERINGCHANGED = 799,
			DWMCOLORIZATIONCOLORCHANGED = 800,
			DWMWINDOWMAXIMIZEDCHANGE = 801,
			GETTITLEBARINFOEX = 831,
			DWMSENDICONICTHUMBNAIL = 803,
			DWMSENDICONICLIVEPREVIEWBITMAP = 806,
			USER = 1024,
			TRAYMOUSEMESSAGE = 2048,
			APP = 32768
		}

		public enum WM_NCHITTEST
		{
			HTERROR = -2,
			HTTRANSPARENT = -1,
			HTNOWHERE = 0,
			HTCLIENT = 1,
			HTCAPTION = 2,
			HTSYSMENU = 3,
			HTGROWBOX = 4,
			HTSIZE = HTGROWBOX,
			HTMENU = 5,
			HTHSCROLL = 6,
			HTVSCROLL = 7,
			HTMINBUTTON = 8,
			HTMAXBUTTON = 9,
			HTLEFT = 10,
			HTRIGHT = 11,
			HTTOP = 12,
			HTTOPLEFT = 13,
			HTTOPRIGHT = 14,
			HTBOTTOM = 15,
			HTBOTTOMLEFT = 16,
			HTBOTTOMRIGHT = 17,
			HTBORDER = 18,
			HTREDUCE = HTMINBUTTON,
			HTZOOM = HTMAXBUTTON,
			HTSIZEFIRST = HTLEFT,
			HTSIZELAST = HTBOTTOMRIGHT,
			HTOBJECT = 19,
			HTCLOSE = 20,
			HTHELP = 21
		}

		public const int SM_CXPADDEDBORDER = 92;

		[DllImport("User32")]
		[return: MarshalAs(UnmanagedType.Bool)]
		public static extern bool IsWindow([In] IntPtr hWnd);

		[DllImport("User32")]
		public static extern int GetSystemMetrics([In] int nIndex);
	}
	internal class Utilities
	{
		private static readonly Version _osVersion = GetOSVersionFromRegistry();

		public static bool IsOSWindows7OrNewer => _osVersion >= new Version(6, 1);

		public static bool IsOSWindows11Insider1OrNewer => _osVersion.Build >= 22523;

		public static bool IsOSWindows11OrNewer => _osVersion.Build >= 22000;

		private static Version GetOSVersionFromRegistry()
		{
			int major = 0;
			object value2;
			if (TryGetRegistryKey("SOFTWARE\\Microsoft\\Windows NT\\CurrentVersion", "CurrentMajorVersionNumber", out var value))
			{
				if (value == null)
				{
					value = 0;
				}
				major = (int)value;
			}
			else if (TryGetRegistryKey("SOFTWARE\\Microsoft\\Windows NT\\CurrentVersion", "CurrentVersion", out value2))
			{
				if (value2 == null)
				{
					value2 = string.Empty;
				}
				string[] array = ((string)value2).Split('.');
				if (array.Length >= 2)
				{
					major = (int.TryParse(array[0], out var result) ? result : 0);
				}
			}
			int minor = 0;
			object value4;
			if (TryGetRegistryKey("SOFTWARE\\Microsoft\\Windows NT\\CurrentVersion", "CurrentMinorVersionNumber", out var value3))
			{
				if (value3 == null)
				{
					value3 = string.Empty;
				}
				minor = (int)value3;
			}
			else if (TryGetRegistryKey("SOFTWARE\\Microsoft\\Windows NT\\CurrentVersion", "CurrentVersion", out value4))
			{
				if (value4 == null)
				{
					value4 = string.Empty;
				}
				string[] array2 = ((string)value4).Split('.');
				if (array2.Length >= 2)
				{
					minor = (int.TryParse(array2[1], out var result2) ? result2 : 0);
				}
			}
			int build = 0;
			if (TryGetRegistryKey("SOFTWARE\\Microsoft\\Windows NT\\CurrentVersion", "CurrentBuildNumber", out var value5))
			{
				if (value5 == null)
				{
					value5 = string.Empty;
				}
				build = (int.TryParse((string)value5, out var result3) ? result3 : 0);
			}
			return new Version(major, minor, build);
		}

		private static bool TryGetRegistryKey(string path, string key, out object value)
		{
			value = null;
			try
			{
				using RegistryKey registryKey = Registry.LocalMachine.OpenSubKey(path);
				if (registryKey == null)
				{
					return false;
				}
				value = registryKey.GetValue(key);
				return value != null;
			}
			catch
			{
				return false;
			}
		}
	}
	internal static class UxTheme
	{
		public enum WINDOWTHEMEATTRIBUTETYPE : uint
		{
			WTA_NONCLIENT = 1u
		}

		[Flags]
		public enum WTNCA : uint
		{
			NODRAWCAPTION = 1u,
			NODRAWICON = 2u,
			NOSYSMENU = 4u,
			NOMIRRORHELP = 8u,
			VALIDBITS = NODRAWCAPTION | NODRAWICON | NOSYSMENU | NOMIRRORHELP
		}

		[StructLayout(LayoutKind.Explicit)]
		public struct WTA_OPTIONS
		{
			public const uint Size = 8u;

			[FieldOffset(0)]
			public WTNCA dwFlags;

			[FieldOffset(4)]
			public WTNCA dwMask;
		}

		[DllImport("uxtheme.dll", PreserveSig = false)]
		public static extern void SetWindowThemeAttribute([In] IntPtr hWnd, [In] WINDOWTHEMEATTRIBUTETYPE eAttribute, [In] ref WTA_OPTIONS pvAttribute, [In] uint cbAttribute);

		[DllImport("uxtheme.dll")]
		[return: MarshalAs(UnmanagedType.Bool)]
		public static extern bool IsThemeActive();

		[DllImport("uxtheme.dll", CharSet = CharSet.Unicode)]
		public static extern int GetCurrentThemeName([Out] StringBuilder pszThemeFileName, [In] int dwMaxNameChars, [Out] StringBuilder pszColorBuff, [In] int cchMaxColorChars, [Out] StringBuilder pszSizeBuff, [In] int cchMaxSizeChars);
	}
	public static class WindowBackdrop
	{
		public static bool IsSupported(WindowBackdropType backdropType)
		{
			return backdropType switch
			{
				WindowBackdropType.Auto => Utilities.IsOSWindows11Insider1OrNewer, 
				WindowBackdropType.Tabbed => Utilities.IsOSWindows11Insider1OrNewer, 
				WindowBackdropType.Mica => Utilities.IsOSWindows11OrNewer, 
				WindowBackdropType.Acrylic => Utilities.IsOSWindows7OrNewer, 
				WindowBackdropType.None => true, 
				_ => false, 
			};
		}

		public static bool ApplyBackdrop(Window window, WindowBackdropType backdropType)
		{
			if (window == null)
			{
				return false;
			}
			if (window.IsLoaded)
			{
				IntPtr handle = new WindowInteropHelper(window).Handle;
				if (handle == IntPtr.Zero)
				{
					return false;
				}
				return ApplyBackdrop(handle, backdropType);
			}
			window.Loaded += (object sender, RoutedEventArgs _) =>
			{
				IntPtr intPtr = new WindowInteropHelper((sender as Window) ?? null)?.Handle ?? IntPtr.Zero;
				if (!(intPtr == IntPtr.Zero))
				{
					ApplyBackdrop(intPtr, backdropType);
				}
			};
			return true;
		}

		public static bool ApplyBackdrop(IntPtr hWnd, WindowBackdropType backdropType)
		{
			if (hWnd == IntPtr.Zero)
			{
				return false;
			}
			if (!User32.IsWindow(hWnd))
			{
				return false;
			}
			if (ApplicationThemeManager.GetAppTheme() == ApplicationTheme.Dark)
			{
				UnsafeNativeMethods.ApplyWindowDarkMode(hWnd);
			}
			else
			{
				UnsafeNativeMethods.RemoveWindowDarkMode(hWnd);
			}
			UnsafeNativeMethods.RemoveWindowCaption(hWnd);
			if (!Utilities.IsOSWindows11Insider1OrNewer)
			{
				if (backdropType != WindowBackdropType.None)
				{
					return ApplyLegacyMicaBackdrop(hWnd);
				}
				return false;
			}
			return backdropType switch
			{
				WindowBackdropType.Auto => ApplyDwmwWindowAttrubute(hWnd, Dwmapi.DWMSBT.DWMSBT_AUTO), 
				WindowBackdropType.Mica => ApplyDwmwWindowAttrubute(hWnd, Dwmapi.DWMSBT.DWMSBT_MAINWINDOW), 
				WindowBackdropType.Acrylic => ApplyDwmwWindowAttrubute(hWnd, Dwmapi.DWMSBT.DWMSBT_TRANSIENTWINDOW), 
				WindowBackdropType.Tabbed => ApplyDwmwWindowAttrubute(hWnd, Dwmapi.DWMSBT.DWMSBT_TABBEDWINDOW), 
				_ => ApplyDwmwWindowAttrubute(hWnd, Dwmapi.DWMSBT.DWMSBT_DISABLE), 
			};
		}

		public static bool RemoveBackdrop(Window? window)
		{
			if (window == null)
			{
				return false;
			}
			return RemoveBackdrop(new WindowInteropHelper(window).Handle);
		}

		public static bool RemoveBackdrop(IntPtr hWnd)
		{
			if (hWnd == IntPtr.Zero)
			{
				return false;
			}
			RestoreContentBackground(hWnd);
			if (hWnd == IntPtr.Zero)
			{
				return false;
			}
			if (!User32.IsWindow(hWnd))
			{
				return false;
			}
			int pvAttribute = 0;
			int pvAttribute2 = 1;
			Dwmapi.DwmSetWindowAttribute(hWnd, 1029, ref pvAttribute, Marshal.SizeOf(typeof(int)));
			Dwmapi.DwmSetWindowAttribute(hWnd, 38, ref pvAttribute2, Marshal.SizeOf(typeof(int)));
			return true;
		}

		public static bool RemoveBackground(Window? window)
		{
			if (window == null)
			{
				return false;
			}
			window.SetCurrentValue(Control.BackgroundProperty, Brushes.Transparent);
			IntPtr handle = new WindowInteropHelper(window).Handle;
			if (handle == IntPtr.Zero)
			{
				return false;
			}
			HwndSource hwndSource = HwndSource.FromHwnd(handle);
			if (hwndSource?.Handle != IntPtr.Zero && hwndSource?.CompositionTarget != null)
			{
				hwndSource.CompositionTarget.BackgroundColor = Colors.Transparent;
			}
			return true;
		}

		private static bool ApplyDwmwWindowAttrubute(IntPtr hWnd, Dwmapi.DWMSBT dwmSbt)
		{
			if (hWnd == IntPtr.Zero)
			{
				return false;
			}
			if (!User32.IsWindow(hWnd))
			{
				return false;
			}
			int pvAttribute = (int)dwmSbt;
			return Dwmapi.DwmSetWindowAttribute(hWnd, 38, ref pvAttribute, Marshal.SizeOf(typeof(int))) == 0;
		}

		private static bool ApplyLegacyMicaBackdrop(IntPtr hWnd)
		{
			int pvAttribute = 1;
			return Dwmapi.DwmSetWindowAttribute(hWnd, 1029, ref pvAttribute, Marshal.SizeOf(typeof(int))) == 0;
		}

		private static bool ApplyLegacyAcrylicBackdrop(IntPtr hWnd)
		{
			throw new NotImplementedException();
		}

		private static bool RestoreContentBackground(IntPtr hWnd)
		{
			if (hWnd == IntPtr.Zero)
			{
				return false;
			}
			if (!User32.IsWindow(hWnd))
			{
				return false;
			}
			HwndSource hwndSource = HwndSource.FromHwnd(hWnd);
			if (hwndSource?.Handle != IntPtr.Zero && hwndSource?.CompositionTarget != null)
			{
				hwndSource.CompositionTarget.BackgroundColor = SystemColors.WindowColor;
			}
			if (hwndSource?.RootVisual is Window window)
			{
				object obj = window.Resources["ApplicationBackgroundBrush"];
				if (!(obj is SolidColorBrush))
				{
					obj = GetFallbackBackgroundBrush();
				}
				window.Background = (SolidColorBrush)obj;
			}
			return true;
		}

		private static Brush GetFallbackBackgroundBrush()
		{
			if (ApplicationThemeManager.GetAppTheme() == ApplicationTheme.HighContrast)
			{
				return ApplicationThemeManager.GetSystemTheme() switch
				{
					SystemTheme.HC1 => (Brush)new SolidColorBrush(Color.FromArgb(byte.MaxValue, 45, 50, 54)), 
					SystemTheme.HC2 => new SolidColorBrush(Color.FromArgb(byte.MaxValue, 0, 0, 0)), 
					SystemTheme.HCBlack => new SolidColorBrush(Color.FromArgb(byte.MaxValue, 32, 32, 32)), 
					_ => new SolidColorBrush(Color.FromArgb(byte.MaxValue, byte.MaxValue, 250, 239)), 
				};
			}
			if (ApplicationThemeManager.GetAppTheme() == ApplicationTheme.Dark)
			{
				return new SolidColorBrush(Color.FromArgb(byte.MaxValue, 32, 32, 32));
			}
			return new SolidColorBrush(Color.FromArgb(byte.MaxValue, 250, 250, 250));
		}
	}
	public enum WindowBackdropType
	{
		None,
		Auto,
		Mica,
		Acrylic,
		Tabbed
	}
	public static class WindowBackgroundManager
	{
		public static void ApplyDarkThemeToWindow(Window? window)
		{
			if (window != null)
			{
				if (window.IsLoaded)
				{
					UnsafeNativeMethods.ApplyWindowDarkMode(window);
				}
				window.Loaded += (object sender, RoutedEventArgs _) =>
				{
					UnsafeNativeMethods.ApplyWindowDarkMode(sender as Window);
				};
			}
		}

		public static void RemoveDarkThemeFromWindow(Window? window)
		{
			if (window != null)
			{
				if (window.IsLoaded)
				{
					UnsafeNativeMethods.RemoveWindowDarkMode(window);
				}
				window.Loaded += (object sender, RoutedEventArgs _) =>
				{
					UnsafeNativeMethods.RemoveWindowDarkMode(sender as Window);
				};
			}
		}

		public static void UpdateBackground(Window? window, ApplicationTheme applicationTheme, WindowBackdropType backdrop, bool forceBackground)
		{
			if (window == null)
			{
				return;
			}
			WindowBackdrop.RemoveBackdrop(window);
			if (applicationTheme == ApplicationTheme.HighContrast)
			{
				backdrop = WindowBackdropType.None;
			}
			WindowBackdrop.ApplyBackdrop(window, backdrop);
			if (applicationTheme == ApplicationTheme.Dark)
			{
				ApplyDarkThemeToWindow(window);
			}
			else
			{
				RemoveDarkThemeFromWindow(window);
			}
			foreach (object ownedWindow in window.OwnedWindows)
			{
				if (ownedWindow is Window window2)
				{
					WindowBackdrop.ApplyBackdrop(window2, backdrop);
					if (applicationTheme == ApplicationTheme.Dark)
					{
						ApplyDarkThemeToWindow(window2);
					}
					else
					{
						RemoveDarkThemeFromWindow(window2);
					}
				}
			}
		}
	}
	public enum WindowCornerPreference
	{
		Default,
		DoNotRound,
		Round,
		RoundSmall
	}
}
namespace StoreInstaller.Telemetry
{
	[EventSource(Name = "Microsoft.Windows.StoreAgent.Telemetry", Guid = "9bfa0c89-0339-4bd1-b631-e8cd1d909c41")]
	internal sealed class StoreAgentEventSource : TelemetryEventSource
	{
		internal readonly struct WorkItemIdentity
		{
			public string ProductId { get; init; }

			public string PFN { get; init; }

			public uint AttemptNumber { get; init; }

			public uint SystemAttemptNumber { get; init; }

			public uint UserAttemptNumber { get; init; }

			public string ClientAppId { get; init; }
		}

		internal static readonly StoreAgentEventSource Instance = new StoreAgentEventSource();

		private static readonly EventSourceOptions CriticalCoreDataOptions = new EventSourceOptions
		{
			Keywords = (EventKeywords)140737488355328L,
			Tags = (EventTags)524288
		};

		private StoreAgentEventSource()
			: base(TelemetryGroup.WindowsCoreTelemetry)
		{
		}

		[NonEvent]
		public void BeginInstall(string productId, string pfn, string clientAppId, string correlationVector, bool isUpdate)
		{
			Write("BeginInstall", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = productId,
				PFN = pfn,
				CategoryId = string.Empty,
				BundleId = string.Empty,
				IsUpdate = isUpdate,
				IsRemediation = false,
				IsInteractive = true,
				IsMandatory = false,
				IsRestore = false,
				AttemptNumber = 1u,
				SystemAttemptNumber = 0u,
				UserAttemptNumber = 1u,
				ClientAppId = clientAppId,
				ParentBundleId = string.Empty,
				IsBundle = false,
				WUContentId = string.Empty,
				AggregatedPackageFullNames = string.Empty
			});
		}

		[NonEvent]
		public void EndInstall(string productId, string pfn, string clientAppId, string correlationVector, int hResult, ulong stageDurationInMilliseconds, bool isUpdate)
		{
			Write("EndInstall", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = productId,
				PFN = pfn,
				CategoryId = string.Empty,
				BundleId = string.Empty,
				IsUpdate = isUpdate,
				IsRemediation = false,
				IsInteractive = true,
				IsMandatory = false,
				IsRestore = false,
				AttemptNumber = 1u,
				SystemAttemptNumber = 0u,
				UserAttemptNumber = 1u,
				ClientAppId = clientAppId,
				ParentBundleId = string.Empty,
				IsBundle = false,
				WUContentId = string.Empty,
				AggregatedPackageFullNames = string.Empty,
				StageDurationInMilliseconds = stageDurationInMilliseconds,
				HResult = hResult,
				ExtendedHResult = 0
			});
		}

		[NonEvent]
		public void Stats(bool isAutoUpdateEnabled = false, string autoUpdatePauseEndTime = "", string lastAutoUpdateSuccessTime = "", int numUpdatesSinceLastScan = 0, long uptimeInMs = 0L, string storeAppVersion = "", string storePurchaseAppVersion = "", int queueWorkingItemCount = 0, int queuePendingItemCount = 0, int queuePausedItemCount = 0, int queueReadyToDownloadItemCount = 0, int queueErrorItemCount = 0, bool isWUServiceEnabled = false, bool isDOServiceEnabled = false, bool isCTADevice = false, int isCTADeviceandWindowsUpdateAllowed = 0, bool isUSOStoreProviderEnabled = false, bool isScanForUpdatesEnabled = false, DateTime scanForUpdatesLastRunTime = default(DateTime))
		{
			Write("Stats", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				IsAutoUpdateEnabled = isAutoUpdateEnabled,
				AutoUpdatePauseEndTime = (autoUpdatePauseEndTime ?? string.Empty),
				LastAutoUpdateSuccessTime = (lastAutoUpdateSuccessTime ?? string.Empty),
				NumUpdatesSinceLastScan = numUpdatesSinceLastScan,
				UptimeInMs = uptimeInMs,
				StoreAppVersion = (storeAppVersion ?? string.Empty),
				StorePurchaseAppVersion = (storePurchaseAppVersion ?? string.Empty),
				QueueWorkingItemCount = queueWorkingItemCount,
				QueuePendingItemCount = queuePendingItemCount,
				QueuePausedItemCount = queuePausedItemCount,
				QueueReadyToDownloadItemCount = queueReadyToDownloadItemCount,
				QueueErrorItemCount = queueErrorItemCount,
				IsWUServiceEnabled = isWUServiceEnabled,
				IsDOServiceEnabled = isDOServiceEnabled,
				IsCTADevice = isCTADevice,
				IsCTADeviceandWindowsUpdateAllowed = isCTADeviceandWindowsUpdateAllowed,
				IsUSOStoreProviderEnabled = isUSOStoreProviderEnabled,
				IsScanForUpdatesEnabled = isScanForUpdatesEnabled,
				ScanForUpdatesLastRunTime = scanForUpdatesLastRunTime
			});
		}

		[NonEvent]
		public void InstallRequestReceived(string correlationVector, string clientId, string storeId)
		{
			Write("InstallRequestReceived", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ClientId = clientId,
				StoreId = storeId
			});
		}

		[NonEvent]
		public void InstallOperationRequest(string correlationVector, string productId, string skuId, string catalogId, string bundleId, string volumePath)
		{
			Write("InstallOperationRequest", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = productId,
				SkuId = skuId,
				CatalogId = catalogId,
				BundleId = bundleId,
				VolumePath = volumePath
			});
		}

		[NonEvent]
		public void FulfillmentInitiate(string correlationVector, string productId, string pfn, string installedPfn, string catalogId, string fulfillmentPluginId, string pluginTelemetryData, int pluginWorkCreationHr, string clientAppId)
		{
			Write("FulfillmentInitiate", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = productId,
				PFN = pfn,
				InstalledPFuN = installedPfn,
				CatalogId = catalogId,
				FulfillmentPluginId = fulfillmentPluginId,
				PluginTelemetryData = pluginTelemetryData,
				PluginWorkCreationHr = pluginWorkCreationHr,
				ClientAppId = clientAppId,
				QueueItemsTotal = 0,
				QueueItemsWorking = 0,
				QueueItemsPending = 0,
				QueueItemsIdle = 0,
				QueueOpenSlots = 0
			});
		}

		[NonEvent]
		public void BeginSearchUpdatePackages(in WorkItemIdentity id, string correlationVector)
		{
			WriteWorkItem("BeginSearchUpdatePackages", in id, correlationVector);
		}

		[NonEvent]
		public void EndSearchUpdatePackages(in WorkItemIdentity id, string correlationVector, string aggregatedPackageFullNames, ulong stageDurationInMilliseconds, int hResult)
		{
			Write("EndSearchUpdatePackages", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = id.ProductId,
				PFN = id.PFN,
				CategoryId = string.Empty,
				BundleId = string.Empty,
				IsUpdate = false,
				IsRemediation = false,
				IsInteractive = true,
				IsMandatory = false,
				IsRestore = false,
				AttemptNumber = id.AttemptNumber,
				SystemAttemptNumber = id.SystemAttemptNumber,
				UserAttemptNumber = id.UserAttemptNumber,
				ClientAppId = id.ClientAppId,
				ParentBundleId = string.Empty,
				IsBundle = false,
				WUContentId = string.Empty,
				UpdateId = string.Empty,
				AggregatedPackageFullNames = aggregatedPackageFullNames,
				StageDurationInMilliseconds = stageDurationInMilliseconds,
				HResult = hResult
			});
		}

		[NonEvent]
		public void BeginAcquireLicense(in WorkItemIdentity id, string correlationVector, string aggregatedPackageFullNames)
		{
			WriteWorkItemWithAggregate("BeginAcquireLicense", in id, correlationVector, aggregatedPackageFullNames);
		}

		[NonEvent]
		public void EndAcquireLicense(in WorkItemIdentity id, string correlationVector, string aggregatedPackageFullNames, ulong stageDurationInMilliseconds, int hResult)
		{
			Write("EndAcquireLicense", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = id.ProductId,
				PFN = id.PFN,
				CategoryId = string.Empty,
				BundleId = string.Empty,
				IsUpdate = false,
				IsRemediation = false,
				IsInteractive = true,
				IsMandatory = false,
				IsRestore = false,
				AttemptNumber = id.AttemptNumber,
				SystemAttemptNumber = id.SystemAttemptNumber,
				UserAttemptNumber = id.UserAttemptNumber,
				ClientAppId = id.ClientAppId,
				ParentBundleId = string.Empty,
				IsBundle = false,
				WUContentId = string.Empty,
				AggregatedPackageFullNames = aggregatedPackageFullNames,
				StageDurationInMilliseconds = stageDurationInMilliseconds,
				HResult = hResult
			});
		}

		[NonEvent]
		public void BeginStoreAgentDownload(in WorkItemIdentity id, string correlationVector, string aggregatedPackageFullNames)
		{
			WriteWorkItemWithAggregate("BeginDownload", in id, correlationVector, aggregatedPackageFullNames);
		}

		[NonEvent]
		public void EndStoreAgentDownload(in WorkItemIdentity id, string correlationVector, string aggregatedPackageFullNames, long downloadSize, ulong stageDurationInMilliseconds, int hResult, int extendedHResult)
		{
			Write("EndDownload", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = id.ProductId,
				PFN = id.PFN,
				CategoryId = string.Empty,
				BundleId = string.Empty,
				IsUpdate = false,
				IsRemediation = false,
				IsInteractive = true,
				IsMandatory = false,
				IsRestore = false,
				AttemptNumber = id.AttemptNumber,
				SystemAttemptNumber = id.SystemAttemptNumber,
				UserAttemptNumber = id.UserAttemptNumber,
				ClientAppId = id.ClientAppId,
				ParentBundleId = string.Empty,
				IsBundle = false,
				WUContentId = string.Empty,
				AggregatedPackageFullNames = aggregatedPackageFullNames,
				UpdateId = string.Empty,
				DownloadSize = downloadSize,
				StageDurationInMilliseconds = stageDurationInMilliseconds,
				HResult = hResult,
				ExtendedHResult = extendedHResult
			});
		}

		[NonEvent]
		public void BeginStoreAgentInstall(in WorkItemIdentity id, string correlationVector, string aggregatedPackageFullNames)
		{
			WriteWorkItemWithAggregate("BeginInstall", in id, correlationVector, aggregatedPackageFullNames);
		}

		[NonEvent]
		public void EndStoreAgentInstall(in WorkItemIdentity id, string correlationVector, string aggregatedPackageFullNames, ulong stageDurationInMilliseconds, int hResult, int extendedHResult)
		{
			Write("EndInstall", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = id.ProductId,
				PFN = id.PFN,
				CategoryId = string.Empty,
				BundleId = string.Empty,
				IsUpdate = false,
				IsRemediation = false,
				IsInteractive = true,
				IsMandatory = false,
				IsRestore = false,
				AttemptNumber = id.AttemptNumber,
				SystemAttemptNumber = id.SystemAttemptNumber,
				UserAttemptNumber = id.UserAttemptNumber,
				ClientAppId = id.ClientAppId,
				ParentBundleId = string.Empty,
				IsBundle = false,
				WUContentId = string.Empty,
				UpdateId = string.Empty,
				AggregatedPackageFullNames = aggregatedPackageFullNames,
				StageDurationInMilliseconds = stageDurationInMilliseconds,
				HResult = hResult,
				ExtendedHResult = extendedHResult
			});
		}

		[NonEvent]
		public void FulfillmentComplete(string correlationVector, string productId, string pfn, string catalogId, bool failedRetry, ulong downloadSize, bool isInteractive, string clientAppId, int hResult)
		{
			Write("FulfillmentComplete", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = productId,
				PFN = pfn,
				CatalogId = catalogId,
				FailedRetry = failedRetry,
				DownloadSize = downloadSize,
				IsInteractive = isInteractive,
				ClientAppId = clientAppId,
				HResult = hResult
			});
		}

		[NonEvent]
		public void AbortedInstallation(in WorkItemIdentity id, string correlationVector, string aggregatedPackageFullNames, int hResult)
		{
			Write("AbortedInstallation", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = id.ProductId,
				PFN = id.PFN,
				CategoryId = string.Empty,
				BundleId = string.Empty,
				IsUpdate = false,
				IsRemediation = false,
				IsInteractive = true,
				IsMandatory = false,
				IsRestore = false,
				AttemptNumber = id.AttemptNumber,
				SystemAttemptNumber = id.SystemAttemptNumber,
				UserAttemptNumber = id.UserAttemptNumber,
				ClientAppId = id.ClientAppId,
				ParentBundleId = string.Empty,
				IsBundle = false,
				WUContentId = string.Empty,
				AggregatedPackageFullNames = aggregatedPackageFullNames,
				HResult = hResult
			});
		}

		[NonEvent]
		public void CancelInstallation(in WorkItemIdentity id, string correlationVector, string aggregatedPackageFullNames, int previousInstallState, int previousHResult, string relatedCorrelationVector)
		{
			Write("CancelInstallation", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = id.ProductId,
				PFN = id.PFN,
				CategoryId = string.Empty,
				BundleId = string.Empty,
				IsUpdate = false,
				IsRemediation = false,
				IsInteractive = true,
				IsMandatory = false,
				IsRestore = false,
				AttemptNumber = id.AttemptNumber,
				SystemAttemptNumber = id.SystemAttemptNumber,
				UserAttemptNumber = id.UserAttemptNumber,
				ClientAppId = id.ClientAppId,
				ParentBundleId = string.Empty,
				IsBundle = false,
				WUContentId = string.Empty,
				AggregatedPackageFullNames = aggregatedPackageFullNames,
				PreviousInstallState = previousInstallState,
				PreviousHResult = previousHResult,
				RelatedCV = relatedCorrelationVector
			});
		}

		[NonEvent]
		public void StateTransition(string correlationVector, string productId, string pfn, string catalogId, string fulfillmentPluginId, string pluginTelemetryData, string prevState, string newState, int pluginLastStage, int hResult)
		{
			Write("StateTransition", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = productId,
				PFN = pfn,
				CatalogId = catalogId,
				FulfillmentPluginId = fulfillmentPluginId,
				PluginTelemetryData = pluginTelemetryData,
				PrevState = prevState,
				NewState = newState,
				PluginLastStage = pluginLastStage,
				HResult = hResult
			});
		}

		[NonEvent]
		public void DownloadProgressHeartbeat(string correlationVector, string clientAppId, string productId, string pfn, long downloadSize, ulong previousPercentDownloaded, ulong currentPercentDownloaded, ulong previousTotalBytesDownloaded, ulong currentTotalBytesDownloaded, ulong timeSinceLastDownloadProgress)
		{
			Write("DownloadProgressHeartbeat", CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ClientAppId = clientAppId,
				ProductId = productId,
				PFN = pfn,
				DownloadSize = downloadSize,
				IsInteractive = true,
				IsInstall = true,
				PreviousPercentDownloaded = previousPercentDownloaded,
				CurrentPercentDownloaded = currentPercentDownloaded,
				PreviousTotalBytesDownloaded = previousTotalBytesDownloaded,
				CurrentTotalBytesDownloaded = currentTotalBytesDownloaded,
				TimeSinceLastDownloadProgress = timeSinceLastDownloadProgress
			});
		}

		[NonEvent]
		private void WriteWorkItem(string eventName, in WorkItemIdentity id, string correlationVector)
		{
			Write(eventName, CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = id.ProductId,
				PFN = id.PFN,
				CategoryId = string.Empty,
				BundleId = string.Empty,
				IsUpdate = false,
				IsRemediation = false,
				IsInteractive = true,
				IsMandatory = false,
				IsRestore = false,
				AttemptNumber = id.AttemptNumber,
				SystemAttemptNumber = id.SystemAttemptNumber,
				UserAttemptNumber = id.UserAttemptNumber,
				ClientAppId = id.ClientAppId,
				ParentBundleId = string.Empty,
				IsBundle = false,
				WUContentId = string.Empty
			});
		}

		[NonEvent]
		private void WriteWorkItemWithAggregate(string eventName, in WorkItemIdentity id, string correlationVector, string aggregatedPackageFullNames)
		{
			Write(eventName, CriticalCoreDataOptions, new
			{
				PartA_PrivTags = PartA_PrivTags.SoftwareSetupAndInventory,
				__TlgCV__ = correlationVector,
				ProductId = id.ProductId,
				PFN = id.PFN,
				CategoryId = string.Empty,
				BundleId = string.Empty,
				IsUpdate = false,
				IsRemediation = false,
				IsInteractive = true,
				IsMandatory = false,
				IsRestore = false,
				AttemptNumber = id.AttemptNumber,
				SystemAttemptNumber = id.SystemAttemptNumber,
				UserAttemptNumber = id.UserAttemptNumber,
				ClientAppId = id.ClientAppId,
				ParentBundleId = string.Empty,
				IsBundle = false,
				WUContentId = string.Empty,
				AggregatedPackageFullNames = aggregatedPackageFullNames
			});
		}
	}
	internal sealed class StoreAgentTelemetryContext
	{
		private enum Phase
		{
			None,
			Search,
			License,
			Download,
			Install
		}

		private readonly StoreEventLogger _eventLogger;

		private readonly StoreAgentEventSource _provider;

		private readonly string _productId;

		private readonly string _clientId;

		private readonly string _clientAppId;

		private readonly string _fulfillmentPluginId;

		private const uint SystemAttemptNumber = 0u;

		private const uint UserAttemptNumber = 1u;

		private const uint AttemptNumber = 1u;

		private int _cvCounter = 2;

		private readonly Stopwatch _searchStopwatch = new Stopwatch();

		private readonly Stopwatch _licenseStopwatch = new Stopwatch();

		private readonly Stopwatch _downloadStopwatch = new Stopwatch();

		private readonly Stopwatch _installStopwatch = new Stopwatch();

		private string _fulfillmentCv = string.Empty;

		private string _searchPhaseCv = string.Empty;

		private string _licensePhaseCv = string.Empty;

		private string _downloadPhaseCv = string.Empty;

		private string _installPhaseCv = string.Empty;

		private bool _installRequestEmitted;

		private Phase _openPhase;

		private string _pfn = string.Empty;

		private string _aggregatedPackageFullNames = string.Empty;

		private ulong _observedDownloadSizeBytes;

		private bool _downloadHeartbeatEmitted;

		private volatile bool _aborted;

		private int _envelopeState;

		public string BaseCorrelationVector { get; }

		public string ClientAppId => _clientAppId;

		public string LastCorrelationVector { get; private set; } = string.Empty;

		public StoreAgentTelemetryContext(StoreEventLogger eventLogger, string productId)
		{
			_eventLogger = eventLogger;
			_provider = StoreAgentEventSource.Instance;
			_productId = productId ?? string.Empty;
			_clientId = App.StoreInstallerClientId;
			_clientAppId = "Acquisition;StoreInstaller-" + Process.GetCurrentProcess().ProcessName + "-PRS";
			_fulfillmentPluginId = "PSI";
			string text = Convert.ToBase64String(Guid.NewGuid().ToByteArray()).Substring(0, 22);
			BaseCorrelationVector = text + ".1";
		}

		private string RootCv()
		{
			LastCorrelationVector = BaseCorrelationVector;
			return BaseCorrelationVector;
		}

		private string NextCv()
		{
			int num = Interlocked.Increment(ref _cvCounter);
			LastCorrelationVector = $"{BaseCorrelationVector}.{num}";
			return LastCorrelationVector;
		}

		private StoreAgentEventSource.WorkItemIdentity Identity()
		{
			return new StoreAgentEventSource.WorkItemIdentity
			{
				ProductId = _productId,
				PFN = _pfn,
				AttemptNumber = 1u,
				SystemAttemptNumber = 0u,
				UserAttemptNumber = 1u,
				ClientAppId = _clientAppId
			};
		}

		private string StageCommonFields()
		{
			return $"ProductId={_productId}, PFN={_pfn}, AttemptNumber={1u}, SystemAttemptNumber={0u}, UserAttemptNumber={1u}, ClientAppId={_clientAppId}";
		}

		public void UpdatePFN(string pfn)
		{
			_pfn = pfn ?? string.Empty;
		}

		public void UpdateAggregatedPackageFullNames(string aggregatedPackageFullNames)
		{
			_aggregatedPackageFullNames = aggregatedPackageFullNames ?? string.Empty;
		}

		public void UpdateDownloadSize(ulong observedDownloadSizeBytes)
		{
			_observedDownloadSizeBytes = observedDownloadSizeBytes;
		}

		public void TraceInstallRequestReceived(string skuId = "0010")
		{
			_installRequestEmitted = true;
			string text = (string.IsNullOrEmpty(skuId) ? _productId : (_productId + "/" + skuId));
			_eventLogger?.LogInformation("Telemetry: InstallRequestReceived, ClientId=" + _clientId + ", StoreId=" + text + ", CV=" + BaseCorrelationVector, 173u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceInstallRequestReceived");
			_provider.InstallRequestReceived(RootCv(), _clientId, text);
		}

		public void TraceInstallRequestReceivedIfNotYet(string skuId = "0010")
		{
			if (!_installRequestEmitted)
			{
				TraceInstallRequestReceived(skuId);
			}
		}

		public void TraceInstallOperationRequest(string skuId = "0010", string catalogId = "", string bundleId = "", string volumePath = "C:\\")
		{
			_eventLogger?.LogInformation("Telemetry: InstallOperationRequest, ProductId=" + _productId + ", SkuId=" + skuId + ", CatalogId=" + catalogId + ", BundleId=" + bundleId + ", VolumePath=" + volumePath + ", CV=" + BaseCorrelationVector, 186u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceInstallOperationRequest");
			_provider.InstallOperationRequest(RootCv(), _productId, skuId, catalogId, bundleId, volumePath);
		}

		public void TraceFulfillmentInitiate(string pfn = "")
		{
			_aborted = false;
			_observedDownloadSizeBytes = 0uL;
			Interlocked.Exchange(ref _envelopeState, 1);
			_fulfillmentCv = NextCv();
			_eventLogger?.LogInformation("Telemetry: FulfillmentInitiate, ProductId=" + _productId + ", PFN=" + pfn + ", InstalledPFuN=, CatalogId=, FulfillmentPluginId=" + _fulfillmentPluginId + ", PluginTelemetryData=, ClientAppId=" + _clientAppId + ", CV=" + _fulfillmentCv, 197u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceFulfillmentInitiate");
			_provider.FulfillmentInitiate(_fulfillmentCv, _productId, pfn, string.Empty, string.Empty, _fulfillmentPluginId, string.Empty, 0, _clientAppId);
		}

		public void TraceBeginSearchUpdatePackages()
		{
			_searchStopwatch.Restart();
			_searchPhaseCv = NextCv();
			_openPhase = Phase.Search;
			_eventLogger?.LogInformation("Telemetry: BeginSearchUpdatePackages, " + StageCommonFields() + ", CV=" + _searchPhaseCv, 207u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceBeginSearchUpdatePackages");
			StoreAgentEventSource.WorkItemIdentity id = Identity();
			_provider.BeginSearchUpdatePackages(in id, _searchPhaseCv);
		}

		public void TraceEndSearchUpdatePackages(int hResult = 0)
		{
			if (!_aborted)
			{
				_openPhase = Phase.None;
				_searchStopwatch.Stop();
				ulong elapsedMilliseconds = (ulong)_searchStopwatch.ElapsedMilliseconds;
				_eventLogger?.LogInformation($"Telemetry: EndSearchUpdatePackages, {StageCommonFields()}, AggregatedPackageFullNames={_aggregatedPackageFullNames}, StageDurationInMilliseconds={elapsedMilliseconds}, HResult={hResult}, CV={_searchPhaseCv}", 219u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceEndSearchUpdatePackages");
				StoreAgentEventSource.WorkItemIdentity id = Identity();
				_provider.EndSearchUpdatePackages(in id, _searchPhaseCv, _aggregatedPackageFullNames, elapsedMilliseconds, hResult);
			}
		}

		public void TraceBeginAcquireLicense()
		{
			_licenseStopwatch.Restart();
			_licensePhaseCv = NextCv();
			_openPhase = Phase.License;
			_eventLogger?.LogInformation("Telemetry: BeginAcquireLicense, " + StageCommonFields() + ", AggregatedPackageFullNames=" + _aggregatedPackageFullNames + ", CV=" + _licensePhaseCv, 230u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceBeginAcquireLicense");
			StoreAgentEventSource.WorkItemIdentity id = Identity();
			_provider.BeginAcquireLicense(in id, _licensePhaseCv, _aggregatedPackageFullNames);
		}

		public void TraceEndAcquireLicense(int hResult = 0)
		{
			if (!_aborted)
			{
				_openPhase = Phase.None;
				_licenseStopwatch.Stop();
				ulong elapsedMilliseconds = (ulong)_licenseStopwatch.ElapsedMilliseconds;
				_eventLogger?.LogInformation($"Telemetry: EndAcquireLicense, {StageCommonFields()}, AggregatedPackageFullNames={_aggregatedPackageFullNames}, StageDurationInMilliseconds={elapsedMilliseconds}, HResult={hResult}, CV={_licensePhaseCv}", 242u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceEndAcquireLicense");
				StoreAgentEventSource.WorkItemIdentity id = Identity();
				_provider.EndAcquireLicense(in id, _licensePhaseCv, _aggregatedPackageFullNames, elapsedMilliseconds, hResult);
			}
		}

		public void TraceBeginDownload()
		{
			_downloadStopwatch.Restart();
			_downloadPhaseCv = NextCv();
			_openPhase = Phase.Download;
			_downloadHeartbeatEmitted = false;
			_eventLogger?.LogInformation("Telemetry: BeginDownload, " + StageCommonFields() + ", AggregatedPackageFullNames=" + _aggregatedPackageFullNames + ", CV=" + _downloadPhaseCv, 255u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceBeginDownload");
			StoreAgentEventSource.WorkItemIdentity id = Identity();
			_provider.BeginStoreAgentDownload(in id, _downloadPhaseCv, _aggregatedPackageFullNames);
		}

		public void TraceDownloadProgressHeartbeat(uint currentPercent, ulong currentBytes, ulong totalBytes)
		{
			if (!_downloadHeartbeatEmitted && !_aborted && currentBytes != 0L)
			{
				_downloadHeartbeatEmitted = true;
				_provider.DownloadProgressHeartbeat(_downloadPhaseCv, _clientAppId, _productId, _pfn, (long)totalBytes, 0uL, currentPercent, 0uL, currentBytes, 0uL);
			}
		}

		public void TraceEndDownload(long downloadSizeBytes, int hResult)
		{
			if (!_aborted)
			{
				_openPhase = Phase.None;
				_downloadStopwatch.Stop();
				ulong elapsedMilliseconds = (ulong)_downloadStopwatch.ElapsedMilliseconds;
				_eventLogger?.LogInformation($"Telemetry: EndDownload, {StageCommonFields()}, DownloadSize={downloadSizeBytes}, AggregatedPackageFullNames={_aggregatedPackageFullNames}, StageDurationInMilliseconds={elapsedMilliseconds}, HResult={hResult}, ExtendedHResult=0, CV={_downloadPhaseCv}", 302u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceEndDownload");
				StoreAgentEventSource.WorkItemIdentity id = Identity();
				_provider.EndStoreAgentDownload(in id, _downloadPhaseCv, _aggregatedPackageFullNames, downloadSizeBytes, elapsedMilliseconds, hResult, 0);
			}
		}

		public void TraceBeginInstall()
		{
			_installStopwatch.Restart();
			_installPhaseCv = NextCv();
			_openPhase = Phase.Install;
			_eventLogger?.LogInformation("Telemetry: BeginInstall, " + StageCommonFields() + ", AggregatedPackageFullNames=" + _aggregatedPackageFullNames + ", CV=" + _installPhaseCv, 313u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceBeginInstall");
			StoreAgentEventSource.WorkItemIdentity id = Identity();
			_provider.BeginStoreAgentInstall(in id, _installPhaseCv, _aggregatedPackageFullNames);
		}

		public void TraceEndInstall(int hResult, int extendedHResult = 0)
		{
			if (!_aborted)
			{
				_openPhase = Phase.None;
				_installStopwatch.Stop();
				ulong elapsedMilliseconds = (ulong)_installStopwatch.ElapsedMilliseconds;
				_eventLogger?.LogInformation($"Telemetry: EndInstall, {StageCommonFields()}, AggregatedPackageFullNames={_aggregatedPackageFullNames}, StageDurationInMilliseconds={elapsedMilliseconds}, HResult={hResult}, ExtendedHResult={extendedHResult}, CV={_installPhaseCv}", 325u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceEndInstall");
				StoreAgentEventSource.WorkItemIdentity id = Identity();
				_provider.EndStoreAgentInstall(in id, _installPhaseCv, _aggregatedPackageFullNames, elapsedMilliseconds, hResult, extendedHResult);
			}
		}

		public void TraceFulfillmentComplete(int hResult, ulong downloadSizeBytes = 0uL)
		{
			if (Interlocked.Exchange(ref _envelopeState, 0) == 1)
			{
				LastCorrelationVector = _fulfillmentCv;
				ulong num = ((downloadSizeBytes != 0L) ? downloadSizeBytes : _observedDownloadSizeBytes);
				_eventLogger?.LogInformation($"Telemetry: FulfillmentComplete, ProductId={_productId}, PFN={_pfn}, CatalogId=, FailedRetry=0, DownloadSize={num}, IsInteractive=1, ClientAppId={_clientAppId}, HResult={hResult}, CV={_fulfillmentCv}", 339u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceFulfillmentComplete");
				_provider.FulfillmentComplete(_fulfillmentCv, _productId, _pfn, string.Empty, failedRetry: false, num, isInteractive: true, _clientAppId, hResult);
			}
		}

		public void TraceEndOpenStageAsFailure(int hResult)
		{
			switch (_openPhase)
			{
			case Phase.Search:
				TraceEndSearchUpdatePackages(hResult);
				break;
			case Phase.License:
				TraceEndAcquireLicense(hResult);
				break;
			case Phase.Download:
				TraceEndDownload((long)_observedDownloadSizeBytes, hResult);
				break;
			case Phase.Install:
				TraceEndInstall(hResult);
				break;
			}
		}

		public void TraceAbortedInstallation(int hResult)
		{
			_aborted = true;
			string text = NextCv();
			_eventLogger?.LogInformation($"Telemetry: AbortedInstallation, ProductId={_productId}, PFN={_pfn}, HResult=0x{hResult:X8}, CV={text}", 382u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceAbortedInstallation");
			StoreAgentEventSource.WorkItemIdentity id = Identity();
			_provider.AbortedInstallation(in id, text, _aggregatedPackageFullNames, hResult);
		}

		public void TraceCancelInstallation(int previousInstallState, int previousHResult = 0)
		{
			if (!_aborted)
			{
				string text = NextCv();
				_eventLogger?.LogInformation($"Telemetry: CancelInstallation, ProductId={_productId}, PFN={_pfn}, PrevState={previousInstallState}, PrevHR=0x{previousHResult:X8}, CV={text}", 397u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceCancelInstallation");
				StoreAgentEventSource.WorkItemIdentity id = Identity();
				_provider.CancelInstallation(in id, text, _aggregatedPackageFullNames, previousInstallState, previousHResult, _fulfillmentCv);
			}
		}

		public static string TraceStateTransition(StoreEventLogger eventLogger, string productId, string pfn, string prevState, string newState, int hResult, string correlationVector = "", string fulfillmentPluginId = "PSI")
		{
			string text = (string.IsNullOrEmpty(correlationVector) ? (Convert.ToBase64String(Guid.NewGuid().ToByteArray()).Substring(0, 22) + ".1") : correlationVector);
			eventLogger?.LogInformation("Telemetry: StateTransition, ProductId=" + productId + ", PFN=" + pfn + ", " + prevState + "->" + newState + ", " + $"FulfillmentPluginId={fulfillmentPluginId}, HResult=0x{hResult:X8}, CV={text}", 424u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Telemetry\\StoreAgentTelemetryContext.cs", "TraceStateTransition");
			StoreAgentEventSource.Instance.StateTransition(text, productId ?? string.Empty, pfn ?? string.Empty, string.Empty, fulfillmentPluginId ?? "PSI", string.Empty, prevState ?? string.Empty, newState ?? string.Empty, 0, hResult);
			return text;
		}
	}
	internal class TelemetryContentDetails
	{
		public enum ContentType
		{
			Other,
			Advertisement,
			Editorial,
			Media,
			Product,
			Review,
			Spotlight,
			InlineCTA
		}

		public ContentType ContentTypeId { get; set; }

		public int SlotNumber { get; set; }

		public string ContentName { get; set; }

		public string ContentId { get; set; }

		public string ContentSource { get; set; }

		public string AreaName { get; set; }

		public int CTABehavior { get; set; }

		public string Product { get; set; }

		public string InstallState { get; set; }

		public TelemetryContentDetails(string product, string installState = "", string contentSource = "", string contentId = "", int ctaBehavior = 0)
		{
			ContentTypeId = ContentType.Other;
			SlotNumber = 0;
			ContentName = string.Empty;
			ContentId = contentId;
			ContentSource = contentSource;
			AreaName = string.Empty;
			CTABehavior = ctaBehavior;
			Product = product;
			InstallState = installState;
		}

		public JsonObject ToJson()
		{
			JsonObject jsonObject = new JsonObject
			{
				{
					"contentType",
					(IJsonValue)JsonValue.CreateStringValue(ContentTypeId.ToString())
				},
				{
					"slotNumber",
					(IJsonValue)JsonValue.CreateStringValue(SlotNumber.ToString())
				},
				{
					"contentName",
					(IJsonValue)JsonValue.CreateStringValue(ContentName)
				},
				{
					"contentSource",
					(IJsonValue)JsonValue.CreateStringValue(ContentSource)
				},
				{
					"areaName",
					(IJsonValue)JsonValue.CreateStringValue(AreaName)
				},
				{
					"product",
					(IJsonValue)JsonValue.CreateStringValue(Product)
				},
				{
					"ctaBehavior",
					(IJsonValue)JsonValue.CreateStringValue(CTABehavior.ToString())
				}
			};
			if (!string.IsNullOrEmpty(InstallState))
			{
				((IDictionary<string, IJsonValue>)jsonObject).Add("contentId", (IJsonValue)JsonValue.CreateStringValue(InstallState));
			}
			else
			{
				((IDictionary<string, IJsonValue>)jsonObject).Add("contentId", (IJsonValue)JsonValue.CreateStringValue(ContentId));
			}
			return jsonObject;
		}
	}
}
namespace StoreInstaller.Telemetry.LinkedEvents
{
	internal interface ILinkedEventLogger
	{
		void Write<TData, TMetadata>(TData data, Func<ILinkedEvent, TMetadata> metadataFactory) where TData : LinkedEventData where TMetadata : LinkedEventContextContainer;

		ILinkedEventLogger Clone();
	}
	internal static class LinkedEventContextFactory
	{
		public static LinkedEventContextContainer.GeneralContext GetGeneralContext(ILinkedEvent e)
		{
			return new LinkedEventContextContainer.GeneralContext();
		}

		public static LinkedEventContextContainer.ProductAndPageContext GetProductAndPageContext(ILinkedEvent e)
		{
			return new LinkedEventContextContainer.ProductAndPageContext
			{
				Page = TryGetPageContext(e),
				Product = TryGetProductContext(e)
			};
		}

		public static LinkedEventContextContainer.ProductAndPageAndContentContext GetProductAndPageAndContentContext(ILinkedEvent e)
		{
			return new LinkedEventContextContainer.ProductAndPageAndContentContext
			{
				Page = TryGetPageContext(e),
				Product = TryGetProductContext(e),
				Content = TryGetContentContext(e)
			};
		}

		public static LinkedEventContextContainer.ProductAndPageAndContentAndPurchaseContext GetProductAndPageAndContentAndPurchaseContext(ILinkedEvent e)
		{
			return new LinkedEventContextContainer.ProductAndPageAndContentAndPurchaseContext
			{
				Page = TryGetPageContext(e),
				Product = TryGetProductContext(e),
				Content = TryGetContentContext(e),
				Purchase = TryGetPurchaseContext(e)
			};
		}

		private static ILinkedEvent<LinkedEventData.PageShownV2>? TryGetParentPage(this ILinkedEvent e)
		{
			return e.GetAncestors().OfType<ILinkedEvent<LinkedEventData.PageShownV2>>().FirstOrDefault();
		}

		private static LinkedEventContext.PageV2? TryGetPageContext(ILinkedEvent e)
		{
			if (!(e is ILinkedEvent<LinkedEventData.PageShownV2>))
			{
				ILinkedEvent<LinkedEventData.PageShownV2> linkedEvent = e.TryGetParentPage();
				if (linkedEvent != null)
				{
					LinkedEventData.PageShownV2 data = linkedEvent.data;
					if (data != null)
					{
						return new LinkedEventContext.PageV2
						{
							type = data.type,
							id = data.id,
							uri = data.uri,
							tags = data.tags,
							imp = data.imp,
							seq = linkedEvent.seq
						};
					}
				}
			}
			return null;
		}

		private static LinkedEventContext.ProductV1? TryGetProductContext(ILinkedEvent e)
		{
			if (!(e is ILinkedEvent<LinkedEventData.PageShownV2>))
			{
				ILinkedEvent<LinkedEventData.PageShownV2> linkedEvent = e.TryGetParentPage();
				if (linkedEvent != null)
				{
					LinkedEventData.PageShownV2 data = linkedEvent.data;
					if (data != null && data.type == PageType.StoreInstaller)
					{
						return new LinkedEventContext.ProductV1
						{
							pId = linkedEvent.data.id
						};
					}
				}
			}
			return null;
		}

		private static LinkedEventContext.ContentV2? TryGetContentContext(ILinkedEvent e)
		{
			if ((!(e is ILinkedEvent<LinkedEventData.PageShownV2>) && !(e is ILinkedEvent<LinkedEventData.ContentShownBase>)) || 1 == 0)
			{
				ILinkedEvent<LinkedEventData.ContentShownBase> linkedEvent = e.GetAncestors().OfType<ILinkedEvent<LinkedEventData.ContentShownBase>>().FirstOrDefault();
				if (linkedEvent != null)
				{
					LinkedEventData.ContentShownBase data = linkedEvent.data;
					if (data != null)
					{
						return new LinkedEventContext.ContentV2
						{
							contentId = data.contentId,
							contentType = data.contentType,
							contentName = data.contentName,
							contentSource = data.contentSource,
							slot = data.slot
						};
					}
				}
			}
			return null;
		}

		private static LinkedEventContext.PurchaseV2? TryGetPurchaseContext(ILinkedEvent e)
		{
			if (!(e is ILinkedEvent<LinkedEventData.PurchaseStartedV4>))
			{
				ILinkedEvent<LinkedEventData.PurchaseStartedV4> linkedEvent = e.GetAncestors().OfType<ILinkedEvent<LinkedEventData.PurchaseStartedV4>>().FirstOrDefault();
				if (linkedEvent != null)
				{
					LinkedEventData.PurchaseStartedV4 data = linkedEvent.data;
					if (data != null)
					{
						return new LinkedEventContext.PurchaseV2
						{
							skuId = data.skuId,
							availabilityId = data.availabilityId,
							price = data.price,
							type = data.type
						};
					}
				}
			}
			return null;
		}
	}
	internal static class LinkedEventExtensions
	{
		private static readonly ConditionalWeakTable<ILinkedEvent, ILinkedEvent> _parentLinks = new ConditionalWeakTable<ILinkedEvent, ILinkedEvent>();

		public static void LinkParent(this ILinkedEvent evt, ILinkedEvent? parent)
		{
			if (parent != null)
			{
				_parentLinks.Add(evt, parent);
			}
		}

		public static ILinkedEvent? TryGetParent(this ILinkedEvent evt)
		{
			if (!_parentLinks.TryGetValue(evt, out ILinkedEvent value))
			{
				return null;
			}
			return value;
		}

		public static IEnumerable<ILinkedEvent> GetAncestors(this ILinkedEvent e)
		{
			for (ILinkedEvent ancestor = e.TryGetParent(); ancestor != null; ancestor = ancestor.TryGetParent())
			{
				yield return ancestor;
			}
		}
	}
	internal class LinkedEventLogger : ILinkedEventLogger
	{
		private readonly StoreAsimovLogger _logger;

		private static string _campaignId = string.Empty;

		private static string _optionalCampaignId = string.Empty;

		private static string _locale = string.Empty;

		private static string _webId = string.Empty;

		private static string _webSessionId = string.Empty;

		protected LinkedEvent? _parent;

		private static int _counter = 0;

		public LinkedEventLogger(StoreAsimovLogger logger)
		{
			_logger = logger;
		}

		protected LinkedEventLogger(StoreAsimovLogger logger, LinkedEvent? parent)
			: this(logger)
		{
			_parent = parent;
		}

		public void Write<TData, TMetadata>(TData data, Func<ILinkedEvent, TMetadata> metadataFactory) where TData : LinkedEventData where TMetadata : LinkedEventContextContainer
		{
			LinkedEvent parent = _parent;
			int nextSequenceNumber = GetNextSequenceNumber();
			_ = DateTimeOffset.UtcNow;
			string correlationVector = GetCorrelationVector(_logger.CorrelationVector.Base, nextSequenceNumber);
			PartAExt_app applicationInfo = new PartAExt_app
			{
				expId = string.Empty,
				userId = string.Empty,
				ver = _logger.GetAppVersion()
			};
			LinkedEventCommonInfo common = new LinkedEventCommonInfo
			{
				Parent = _parent,
				ApplicationInfo = applicationInfo,
				SequenceNumber = nextSequenceNumber,
				ParentSequenceNumber = (parent?.seq ?? 0),
				CorrelationVector = correlationVector
			};
			LinkedEvent<TData, TMetadata> linkedEvent = CreateEvent(common, data, metadataFactory);
			_logger.Write("LinkedEvent", new EventSourceOptions
			{
				Keywords = (EventKeywords)140737488355328L
			}, linkedEvent);
			linkedEvent.metadata = null;
			_parent = linkedEvent;
		}

		public ILinkedEventLogger Clone()
		{
			return new LinkedEventLogger(_logger, _parent);
		}

		public static void SetContext(string campaignId, string optionalCampaignId, string locale, string webId, string webSessionId)
		{
			_campaignId = campaignId;
			_optionalCampaignId = optionalCampaignId;
			_locale = locale;
			_webId = webId;
			_webSessionId = webSessionId;
		}

		private LinkedEvent<TData, TMetadata> CreateEvent<TData, TMetadata>(LinkedEventCommonInfo common, TData data, Func<ILinkedEvent, TMetadata> metadataFactory) where TData : LinkedEventData where TMetadata : LinkedEventContextContainer
		{
			LinkedEvent<TData, TMetadata> linkedEvent = new LinkedEvent<TData, TMetadata>
			{
				data = data,
				PartAExt_app = common.ApplicationInfo,
				__TlgCV__ = common.CorrelationVector,
				seq = common.SequenceNumber,
				pSeq = common.ParentSequenceNumber
			};
			linkedEvent.LinkParent(common.Parent);
			linkedEvent.metadata = metadataFactory(linkedEvent);
			linkedEvent.metadata.General = GetGeneralContext();
			return linkedEvent;
		}

		private LinkedEventContext.GeneralV5 GetGeneralContext()
		{
			return new LinkedEventContext.GeneralV5
			{
				cid = _campaignId,
				ocid = _optionalCampaignId,
				src = string.Empty,
				callerPfn = string.Empty,
				locale = _locale,
				region = StoreEnvironment.Region,
				muid = _logger.Muid,
				flights = _logger.Flights,
				assignmentContext = string.Empty,
				tasGuid = string.Empty,
				webId = _webId,
				webSessionId = _webSessionId
			};
		}

		protected int GetNextSequenceNumber()
		{
			return Interlocked.Increment(ref _counter);
		}

		protected string GetCorrelationVector(string cvRoot, int sequenceNumber)
		{
			return $"{cvRoot}.{sequenceNumber}";
		}
	}
}
namespace StoreInstaller.Resources
{
	internal static class CompressedBinaryResources
	{
		private sealed class BoundedReadStream : Stream
		{
			private readonly Stream _stream;

			private long _remaining;

			public override bool CanRead => true;

			public override bool CanSeek => false;

			public override bool CanWrite => false;

			public override long Length
			{
				get
				{
					throw new NotSupportedException();
				}
			}

			public override long Position
			{
				get
				{
					throw new NotSupportedException();
				}
				set
				{
					throw new NotSupportedException();
				}
			}

			public BoundedReadStream(Stream stream, long length)
			{
				_stream = stream;
				_remaining = length;
			}

			public override int Read(byte[] buffer, int offset, int count)
			{
				int num = _stream.Read(buffer, offset, (int)Math.Min(count, _remaining));
				_remaining -= num;
				return num;
			}

			public override void Flush()
			{
			}

			public override long Seek(long offset, SeekOrigin origin)
			{
				throw new NotSupportedException();
			}

			public override void SetLength(long value)
			{
				throw new NotSupportedException();
			}

			public override void Write(byte[] buffer, int offset, int count)
			{
				throw new NotSupportedException();
			}

			protected override void Dispose(bool disposing)
			{
				if (disposing)
				{
					_stream.Dispose();
				}
				base.Dispose(disposing);
			}
		}

		private const int ResourceFormatMagic = 826430288;

		private const string ResourceName = "StoreInstaller.Resources.BinaryResources.bin";

		public static Stream OpenRead(string resourceName)
		{
			Stream stream = typeof(CompressedBinaryResources).Assembly.GetManifestResourceStream("StoreInstaller.Resources.BinaryResources.bin") ?? throw new InvalidDataException("Missing embedded resource 'StoreInstaller.Resources.BinaryResources.bin'.");
			try
			{
				using BinaryReader binaryReader = new BinaryReader(stream, Encoding.UTF8, leaveOpen: true);
				if (binaryReader.ReadInt32() != 826430288)
				{
					throw new InvalidDataException("The embedded binary resource pack has an unsupported format.");
				}
				int num = binaryReader.ReadInt32();
				for (int i = 0; i < num; i++)
				{
					string text = binaryReader.ReadString();
					int num2 = binaryReader.ReadInt32();
					if (num2 < 0 || num2 > stream.Length - stream.Position)
					{
						throw new InvalidDataException("The embedded binary resource pack is corrupt.");
					}
					if (!text.Equals(resourceName, StringComparison.Ordinal))
					{
						stream.Seek(num2, SeekOrigin.Current);
						continue;
					}
					return new DeflateStream(new BoundedReadStream(stream, num2), CompressionMode.Decompress);
				}
				throw new InvalidDataException("The embedded binary resource pack does not contain '" + resourceName + "'.");
			}
			catch
			{
				stream.Dispose();
				throw;
			}
		}

		public static byte[] ReadAllBytes(string resourceName)
		{
			using Stream stream = OpenRead(resourceName);
			using MemoryStream memoryStream = new MemoryStream();
			stream.CopyTo(memoryStream);
			return memoryStream.ToArray();
		}
	}
	internal static class StringResources
	{
		private const int ResourceFormatMagic = 877810512;

		private const string ResourceName = "StoreInstaller.Resources.StringResources.bin";

		private const string DefaultCulture = "en-US";

		private static IReadOnlyDictionary<string, string> _resources;

		private static IReadOnlyDictionary<string, string> _defaultResources;

		public static void Initialize()
		{
			_resources = null;
			_defaultResources = null;
			using Stream stream = typeof(StringResources).Assembly.GetManifestResourceStream("StoreInstaller.Resources.StringResources.bin") ?? throw new InvalidDataException("Missing embedded resource 'StoreInstaller.Resources.StringResources.bin'.");
			using BinaryReader binaryReader = new BinaryReader(stream, Encoding.UTF8, leaveOpen: false);
			if (binaryReader.ReadInt32() != 877810512)
			{
				throw new InvalidDataException("The embedded string resource pack has an unsupported format.");
			}
			int num = binaryReader.ReadInt32();
			if (num < 0)
			{
				throw new InvalidDataException("The embedded string resource pack is corrupt.");
			}
			string[] array = new string[num];
			for (int i = 0; i < num; i++)
			{
				array[i] = binaryReader.ReadString();
			}
			int num2 = binaryReader.ReadInt32();
			for (int j = 0; j < num2; j++)
			{
				string text = binaryReader.ReadString();
				int num3 = binaryReader.ReadInt32();
				if (num3 < 0 || num3 > stream.Length - stream.Position)
				{
					throw new InvalidDataException("The embedded string resource pack is corrupt.");
				}
				if (text.Equals(StoreEnvironment.Culture, StringComparison.OrdinalIgnoreCase) || text.Equals("en-US", StringComparison.OrdinalIgnoreCase))
				{
					IReadOnlyDictionary<string, string> readOnlyDictionary = ReadCulture(binaryReader.ReadBytes(num3), array);
					if (text.Equals("en-US", StringComparison.OrdinalIgnoreCase))
					{
						_defaultResources = readOnlyDictionary;
					}
					if (text.Equals(StoreEnvironment.Culture, StringComparison.OrdinalIgnoreCase))
					{
						_resources = readOnlyDictionary;
					}
				}
				else
				{
					stream.Seek(num3, SeekOrigin.Current);
				}
			}
			if (_defaultResources == null)
			{
				throw new InvalidDataException("The embedded string resource pack does not contain the default culture 'en-US'.");
			}
			if (_resources == null)
			{
				_resources = _defaultResources;
			}
		}

		public static string GetLocalizedString(string name)
		{
			if (_resources.TryGetValue(name, out var value) && !string.IsNullOrEmpty(value))
			{
				return value;
			}
			if (_defaultResources.TryGetValue(name, out value) && !string.IsNullOrEmpty(value))
			{
				return value;
			}
			return string.Empty;
		}

		internal static IReadOnlyDictionary<string, string> ReadCulture(byte[] compressed, string[] keys)
		{
			using MemoryStream stream = new MemoryStream(compressed, writable: false);
			using DeflateStream input = new DeflateStream(stream, CompressionMode.Decompress);
			using BinaryReader binaryReader = new BinaryReader(input, Encoding.UTF8);
			int num = (keys.Length + 7) / 8;
			byte[] array = binaryReader.ReadBytes(num);
			if (array.Length != num)
			{
				throw new InvalidDataException("The embedded string resource pack is corrupt.");
			}
			if (keys.Length % 8 != 0 && (array[array.Length - 1] & ~((1 << keys.Length % 8) - 1)) != 0)
			{
				throw new InvalidDataException("The embedded string resource pack is corrupt.");
			}
			Dictionary<string, string> dictionary = new Dictionary<string, string>(keys.Length, StringComparer.Ordinal);
			for (int i = 0; i < keys.Length; i++)
			{
				if ((array[i / 8] & (1 << i % 8)) != 0)
				{
					dictionary.Add(keys[i], binaryReader.ReadString());
				}
			}
			if (binaryReader.BaseStream.ReadByte() != -1)
			{
				throw new InvalidDataException("The embedded string resource pack is corrupt.");
			}
			return dictionary;
		}
	}
	internal static class WinMdResourceExtractor
	{
		internal sealed class WinMdFileLock : IDisposable
		{
			private readonly FileStream _stream;

			internal WinMdFileLock(FileStream stream)
			{
				_stream = stream;
			}

			public void Dispose()
			{
				_stream.Dispose();
			}
		}

		private static readonly object _fileLock = new object();

		private static readonly Dictionary<string, WinMdFileLock> _files = new Dictionary<string, WinMdFileLock>(StringComparer.OrdinalIgnoreCase);

		public static string EnsureExtracted(string winmdFileName, string resourceName)
		{
			string directoryName = System.IO.Path.GetDirectoryName(typeof(WinMdResourceExtractor).Assembly.Location.Replace("\\\\", "\\"));
			string text = System.IO.Path.Combine(directoryName, winmdFileName);
			lock (_fileLock)
			{
				if (_files.ContainsKey(text))
				{
					return null;
				}
				_files.Add(text, OpenVerifiedWinMd(text, winmdFileName, () => CompressedBinaryResources.OpenRead(resourceName)));
				return directoryName;
			}
		}

		internal static WinMdFileLock OpenVerifiedWinMd(string path, string winmdFileName, Func<Stream> openExpected)
		{
			for (int i = 0; i < 40; i++)
			{
				if (!File.Exists(path))
				{
					try
					{
						WriteExpected(path, FileMode.CreateNew, openExpected);
					}
					catch (IOException) when (File.Exists(path))
					{
					}
				}
				FileStream fileStream;
				try
				{
					fileStream = new FileStream(path, FileMode.Open, FileAccess.Read, FileShare.Read);
				}
				catch (IOException) when (i < 39)
				{
					Thread.Sleep(50);
					continue;
				}
				if (StreamMatches(fileStream, openExpected))
				{
					return new WinMdFileLock(fileStream);
				}
				fileStream.Dispose();
				if (i == 39)
				{
					break;
				}
				try
				{
					ReplaceWinMd(path, openExpected);
				}
				catch (IOException)
				{
					Thread.Sleep(50);
				}
			}
			throw new InvalidDataException("Existing WinMD '" + winmdFileName + "' does not match the embedded resource.");
		}

		internal static WinMdFileLock OpenVerifiedWinMd(string path, string winmdFileName, byte[] expected)
		{
			return OpenVerifiedWinMd(path, winmdFileName, () => new MemoryStream(expected, writable: false));
		}

		private static void ReplaceWinMd(string path, Func<Stream> openExpected)
		{
			string text = $"{path}.{Guid.NewGuid():N}.tmp";
			try
			{
				WriteExpected(text, FileMode.CreateNew, openExpected);
				File.Replace(text, path, null);
			}
			finally
			{
				if (File.Exists(text))
				{
					File.Delete(text);
				}
			}
		}

		private static void WriteExpected(string path, FileMode mode, Func<Stream> openExpected)
		{
			using Stream stream = openExpected();
			using FileStream fileStream = new FileStream(path, mode, FileAccess.Write, FileShare.None);
			stream.CopyTo(fileStream);
			fileStream.Flush(flushToDisk: true);
		}

		private static bool StreamMatches(Stream actual, Func<Stream> openExpected)
		{
			using Stream stream = openExpected();
			actual.Position = 0L;
			byte[] array = new byte[4096];
			byte[] array2 = new byte[4096];
			while (true)
			{
				int num = ReadBlock(actual, array);
				int num2 = ReadBlock(stream, array2);
				if (num != num2)
				{
					return false;
				}
				if (num == 0)
				{
					break;
				}
				for (int i = 0; i < num; i++)
				{
					if (array[i] != array2[i])
					{
						return false;
					}
				}
			}
			actual.Position = 0L;
			return true;
		}

		private static int ReadBlock(Stream stream, byte[] buffer)
		{
			int i;
			int num;
			for (i = 0; i < buffer.Length; i += num)
			{
				num = stream.Read(buffer, i, buffer.Length - i);
				if (num == 0)
				{
					break;
				}
			}
			return i;
		}
	}
}
namespace StoreInstaller.Models
{
	[DataContract]
	internal class ContentIdAndKeyIdResponse
	{
		[DataMember(IsRequired = true)]
		public ContentIdAndKeyIdItem[] Items { get; set; }
	}
	[DataContract]
	internal class ContentIdAndKeyIdItem
	{
		[DataMember(IsRequired = true)]
		public string ProductId { get; set; }

		[DataMember(IsRequired = true)]
		public string[] ContentIds { get; set; }

		[DataMember(IsRequired = true)]
		public string[] KeyIds { get; set; }
	}
	internal static class PayloadExtensions
	{
		public static Version GetArchitectureMinimum(this PayloadV1 payload, Architecture architecture)
		{
			string text = payload.MinimumOsVersion.Keys.FirstOrDefault((string k) => k.Equals(architecture.ToString(), StringComparison.OrdinalIgnoreCase));
			if (text == null || !payload.MinimumOsVersion.TryGetValue(text, out var value))
			{
				return null;
			}
			byte[] bytes = BitConverter.GetBytes(value);
			return new Version(BitConverter.ToUInt16(bytes, 6), BitConverter.ToUInt16(bytes, 4), BitConverter.ToUInt16(bytes, 2), BitConverter.ToUInt16(bytes, 0));
		}
	}
	[DataContract]
	public class PayloadV1
	{
		[DataMember(Name = "schema", IsRequired = true)]
		public int Schema { get; set; } = 7;

		[DataMember(Name = "expires", IsRequired = true)]
		public long Expires { get; set; }

		[DataMember(Name = "productId", IsRequired = true)]
		public string ProductId { get; set; }

		[DataMember(Name = "installerType", IsRequired = true)]
		public string InstallerType { get; set; }

		[DataMember(Name = "localized", IsRequired = true)]
		public Dictionary<string, LocalizationEntryV1> Localized { get; set; }

		[DataMember(Name = "pfns", IsRequired = true)]
		public string[] PackageFamilyNames { get; set; }

		[DataMember(Name = "markets", IsRequired = true)]
		public string[] Markets { get; set; }

		[DataMember(Name = "ratings", IsRequired = true)]
		public Dictionary<string, RatingEntryV1> Ratings { get; set; }

		[DataMember(Name = "minOS", IsRequired = true)]
		public Dictionary<string, ulong> MinimumOsVersion { get; set; }

		[DataMember(Name = "smode", IsRequired = false)]
		public bool IsSModeCompatible { get; set; }

		[DataMember(Name = "cid", IsRequired = false)]
		public string CampaignId { get; set; }

		[DataMember(Name = "ocid", IsRequired = false)]
		public string OptionalCampaignId { get; set; }

		[DataMember(Name = "referrer", IsRequired = false)]
		public string Referrer { get; set; }

		[DataMember(Name = "defaultLocale", IsRequired = false)]
		public string DefaultLocale { get; set; }

		[DataMember(Name = "flights", IsRequired = false)]
		public string Flights { get; set; }

		[DataMember(Name = "catalogType", IsRequired = false)]
		public string CatalogType { get; set; }

		[DataMember(Name = "launchArgs", IsRequired = false)]
		public string LaunchArgs { get; set; }

		[DataMember(Name = "arch", IsRequired = false)]
		public string Architecture { get; set; }

		[DataMember(Name = "autoUpdate", IsRequired = false)]
		public bool AutoUpdate { get; set; }

		[DataMember(Name = "isHarbor", IsRequired = false)]
		public bool IsHarbor { get; set; }

		public UntrustedDataV1 UntrustedData { get; set; }

		public static bool Validate(PayloadV1 payload, bool isInChinaMarket)
		{
			if (payload == null)
			{
				return false;
			}
			Dictionary<string, RatingEntryV1> ratings = payload.Ratings;
			bool flag = ratings != null && ratings.Count > 0;
			if (isInChinaMarket)
			{
				flag = true;
			}
			if (flag && payload != null && payload.Schema >= 4 && payload.Expires > 0)
			{
				string productId = payload.ProductId;
				if (productId != null && productId.Length > 0)
				{
					string installerType = payload.InstallerType;
					if (installerType != null && installerType.Length > 0)
					{
						Dictionary<string, LocalizationEntryV1> localized = payload.Localized;
						if (localized != null && localized.Count > 0)
						{
							string[] packageFamilyNames = payload.PackageFamilyNames;
							if (packageFamilyNames != null && packageFamilyNames.Length > 0)
							{
								string[] markets = payload.Markets;
								if (markets != null && markets.Length > 0)
								{
									Dictionary<string, ulong> minimumOsVersion = payload.MinimumOsVersion;
									if (minimumOsVersion != null && minimumOsVersion.Count > 0)
									{
										return true;
									}
								}
							}
						}
					}
				}
			}
			return false;
		}
	}
	[DataContract]
	public class LocalizationEntryV1
	{
		[DataMember(Name = "title", IsRequired = true)]
		public string Title { get; set; }

		[DataMember(Name = "publisher", IsRequired = true)]
		public string Publisher { get; set; }

		[DataMember(Name = "logo", IsRequired = true)]
		public string Logo { get; set; }
	}
	[DataContract]
	public class RatingEntryV1
	{
		[DataMember(Name = "level", IsRequired = true)]
		public string Level { get; set; }

		[DataMember(Name = "ageGroup", IsRequired = true)]
		public string AgeGroup { get; set; }

		[DataMember(Name = "descriptors", IsRequired = false)]
		public string[] Descriptors { get; set; }

		[DataMember(Name = "disclaimers", IsRequired = false)]
		public string[] Disclaimers { get; set; }

		[DataMember(Name = "interactives", IsRequired = false)]
		public string[] Interactives { get; set; }
	}
	internal class Product
	{
		public string Title { get; set; }

		public string PublisherName { get; set; }

		public Uri Logo { get; set; }
	}
	public class UntrustedDataV1
	{
		public static readonly byte[] UNTRUSTED_HEADER_TAG = Encoding.UTF8.GetBytes("MSStoreDynTag001");

		public static readonly int UNTRUSTED_HEADER_TAG_LENGTH = UNTRUSTED_HEADER_TAG.Length;

		public static int RequiredDataLength = 48;

		public string WebId { get; private set; } = string.Empty;

		public string WebSessionId { get; private set; } = string.Empty;

		public UntrustedDataV1()
		{
		}

		public UntrustedDataV1(Guid webId, Guid webSessionId)
		{
			if (webId != Guid.Empty && webSessionId != Guid.Empty)
			{
				WebId = webId.ToString();
				WebSessionId = webSessionId.ToString();
			}
		}

		public bool IsValid()
		{
			if (Guid.TryParse(WebId, out var result) && Guid.TryParse(WebSessionId, out var result2) && result != Guid.Empty)
			{
				return result2 != Guid.Empty;
			}
			return false;
		}

		public static UntrustedDataV1 FromByteArray(byte[] data, int offset = 0)
		{
			UntrustedDataV1 untrustedDataV = new UntrustedDataV1();
			bool flag = offset >= 0 && data.Length >= offset + RequiredDataLength;
			int num = 0;
			while (flag && num < UNTRUSTED_HEADER_TAG_LENGTH)
			{
				if (UNTRUSTED_HEADER_TAG[num] != data[offset + num])
				{
					flag = false;
				}
				num++;
			}
			if (flag)
			{
				offset += UNTRUSTED_HEADER_TAG_LENGTH;
				byte[] array = new byte[16];
				Array.Copy(data, offset, array, 0, array.Length);
				Guid guid = new Guid(array);
				offset += 16;
				Array.Copy(data, offset, array, 0, array.Length);
				Guid guid2 = new Guid(array);
				if (guid != Guid.Empty && guid2 != Guid.Empty)
				{
					untrustedDataV.WebId = guid.ToString();
					untrustedDataV.WebSessionId = guid2.ToString();
				}
			}
			return untrustedDataV;
		}

		public byte[] ToByteArray()
		{
			if (!IsValid())
			{
				return Array.Empty<byte>();
			}
			Guid guid = Guid.Parse(WebId);
			Guid guid2 = Guid.Parse(WebSessionId);
			byte[] array = new byte[RequiredDataLength];
			Array.Copy(UNTRUSTED_HEADER_TAG, 0, array, 0, UNTRUSTED_HEADER_TAG_LENGTH);
			Array.Copy(guid.ToByteArray(), 0, array, 16, 16);
			Array.Copy(guid2.ToByteArray(), 0, array, 32, 16);
			return array;
		}
	}
}
namespace StoreInstaller.Interop.Marshalling
{
	public unsafe delegate uint CoCreateFactory<T>(Guid* rclsid, void* pUnkOuter, uint dwClsContext, Guid* riid, out T ppv) where T : class;
	public static class ComMarshaller
	{
		public unsafe static T CreateInstanceFromLocalServer<T>(Guid classId, Guid interfaceId, CoCreateFactory<T> factory) where T : class
		{
			Marshal.ThrowExceptionForHR((int)factory(&classId, null, 4u, &interfaceId, out var ppv));
			return ppv;
		}
	}
}
namespace StoreInstaller.Interop.Windows
{
	internal enum CLSCTX
	{
		CLSCTX_INPROC_SERVER = 1,
		CLSCTX_INPROC_HANDLER = 2,
		CLSCTX_LOCAL_SERVER = 4,
		CLSCTX_INPROC_SERVER16 = 8,
		CLSCTX_REMOTE_SERVER = 16,
		CLSCTX_INPROC_HANDLER16 = 32,
		CLSCTX_RESERVED1 = 64,
		CLSCTX_RESERVED2 = 128,
		CLSCTX_RESERVED3 = 256,
		CLSCTX_RESERVED4 = 512,
		CLSCTX_NO_CODE_DOWNLOAD = 1024,
		CLSCTX_RESERVED5 = 2048,
		CLSCTX_NO_CUSTOM_MARSHAL = 4096,
		CLSCTX_ENABLE_CODE_DOWNLOAD = 8192,
		CLSCTX_NO_FAILURE_LOG = 16384,
		CLSCTX_DISABLE_AAA = 32768,
		CLSCTX_ENABLE_AAA = 65536,
		CLSCTX_FROM_DEFAULT_CONTEXT = 131072,
		CLSCTX_ACTIVATE_X86_SERVER = 262144,
		CLSCTX_ACTIVATE_32_BIT_SERVER = 262145,
		CLSCTX_ACTIVATE_64_BIT_SERVER = 524288,
		CLSCTX_ENABLE_CLOAKING = 1048576,
		CLSCTX_APPCONTAINER = 4194304,
		CLSCTX_ACTIVATE_AAA_AS_IU = 8388608,
		CLSCTX_RESERVED6 = 16777216,
		CLSCTX_ACTIVATE_ARM32_SERVER = 33554432,
		CLSCTX_PS_DLL = int.MinValue
	}
}
namespace StoreInstaller.Helpers
{
	internal static class ArchitectureHelper
	{
		private const string X86Token = "x86";

		private const string X64Token = "x64";

		private const string ArmToken = "arm";

		private const string Arm64Token = "arm64";

		public static bool TryParse(string value, out Architecture architecture)
		{
			Architecture? architecture2 = value?.Trim().ToLowerInvariant() switch
			{
				"x86" => (Architecture?)Architecture.X86, 
				"x64" => Architecture.X64, 
				"arm" => Architecture.Arm, 
				"arm64" => Architecture.Arm64, 
				_ => null, 
			};
			architecture = architecture2.GetValueOrDefault();
			return architecture2.HasValue;
		}

		public static string ToToken(this Architecture architecture)
		{
			return architecture switch
			{
				Architecture.X86 => "x86", 
				Architecture.X64 => "x64", 
				Architecture.Arm => "arm", 
				Architecture.Arm64 => "arm64", 
				_ => null, 
			};
		}

		public static Windows.System.ProcessorArchitecture ToProcessorArchitecture(this Architecture architecture)
		{
			return architecture switch
			{
				Architecture.X86 => Windows.System.ProcessorArchitecture.X86, 
				Architecture.X64 => Windows.System.ProcessorArchitecture.X64, 
				Architecture.Arm => Windows.System.ProcessorArchitecture.Arm, 
				Architecture.Arm64 => Windows.System.ProcessorArchitecture.Arm64, 
				_ => Windows.System.ProcessorArchitecture.Unknown, 
			};
		}
	}
	internal static class ExitCodes
	{
		public const int Success = 0;

		public const int ElevationRequired = 740;

		public const int InstallFailed = 1603;

		public const int InstallSourceNotAvailable = 1612;

		public const int AlreadyRunning = 1618;

		public const int SecurityCheckFailed = 1625;

		public const int RebootRequired = 3010;
	}
	internal static class ForegroundHelper
	{
		private const uint ASFW_ANY = uint.MaxValue;

		[DllImport("user32.dll", ExactSpelling = true, SetLastError = true)]
		[DefaultDllImportSearchPaths(DllImportSearchPath.System32)]
		[return: MarshalAs(UnmanagedType.Bool)]
		private static extern bool AllowSetForegroundWindow(uint dwProcessId);

		public static bool AllowAnyProcessToTakeForeground()
		{
			return AllowSetForegroundWindow(uint.MaxValue);
		}
	}
	public static class LocalizedPropertiesSelector
	{
		private const string LanguageCodeSeparator = "-";

		private static readonly Dictionary<string, string[]> languagePrioritization = new Dictionary<string, string[]>(StringComparer.InvariantCultureIgnoreCase)
		{
			["en"] = new string[3] { "en-us", "en-021", "en-gb" },
			["fr"] = new string[2] { "fr-fr", "fr-ca" }
		};

		public static LocalizationEntryV1 GetLocalizedProperties(this PayloadV1 payload, IReadOnlyList<string> locales)
		{
			LocalizationEntryV1 value = null;
			foreach (string locale in locales)
			{
				value = payload.GetCloseLocalizedPropertiesForLanguage(locale);
				if (value != null)
				{
					return value;
				}
			}
			if (payload.Localized.TryGetValue(payload.DefaultLocale, out value))
			{
				return value;
			}
			value = payload.Localized.FirstOrDefault((KeyValuePair<string, LocalizationEntryV1> l) => string.Equals(l.Key, payload.DefaultLocale, StringComparison.InvariantCultureIgnoreCase)).Value;
			if (value != null)
			{
				return value;
			}
			return payload.Localized.First().Value;
		}

		private static LocalizationEntryV1? GetCloseLocalizedPropertiesForLanguage(this PayloadV1 product, string language)
		{
			if (!product.Localized.Any())
			{
				throw new ArgumentException("the product doesn't have localizedProperties");
			}
			string text = FindClosestLanguage(product.Localized.Keys, language);
			if (!string.IsNullOrEmpty(text) && product.Localized.TryGetValue(text, out var value))
			{
				return value;
			}
			return null;
		}

		public static string FindClosestLanguage(IEnumerable<string> allLanguageCodes, string lookingForLanguageCode)
		{
			if (string.IsNullOrWhiteSpace(lookingForLanguageCode))
			{
				throw new ArgumentNullException("lookingForLanguageCode");
			}
			if (allLanguageCodes == null)
			{
				throw new ArgumentNullException("allLanguageCodes");
			}
			List<string> source = allLanguageCodes.ToList();
			string text = source.FirstOrDefault((string lang) => lang.Equals(lookingForLanguageCode, StringComparison.InvariantCultureIgnoreCase));
			if (string.IsNullOrWhiteSpace(text))
			{
				string firstSectionBeforeSeparator = lookingForLanguageCode.Split(new string[1] { "-" }, 2, StringSplitOptions.RemoveEmptyEntries).First();
				text = source.FirstOrDefault((string lang) => lang.Equals(firstSectionBeforeSeparator, StringComparison.InvariantCultureIgnoreCase));
				if (string.IsNullOrWhiteSpace(text))
				{
					string[] source2 = source.Where((string lang) => lang.StartsWith(firstSectionBeforeSeparator, StringComparison.InvariantCultureIgnoreCase)).ToArray();
					if (source2.Any())
					{
						if (languagePrioritization.TryGetValue(firstSectionBeforeSeparator, out string[] value))
						{
							text = null;
							string[] array = value;
							foreach (string prioLang in array)
							{
								text = source2.FirstOrDefault((string c) => c.Equals(prioLang, StringComparison.InvariantCultureIgnoreCase));
								if (text != null)
								{
									break;
								}
							}
						}
						else
						{
							text = source2.First();
						}
					}
				}
			}
			return text;
		}
	}
	internal static class NativeArchitecture
	{
		private const ushort IMAGE_FILE_MACHINE_ARM64 = 43620;

		private const ushort IMAGE_FILE_MACHINE_AMD64 = 34404;

		private const ushort IMAGE_FILE_MACHINE_I386 = 332;

		private const ushort IMAGE_FILE_MACHINE_ARMNT = 452;

		public static Architecture OSArchitecture { get; } = DetectNativeArchitecture();

		[DllImport("kernel32.dll", SetLastError = true)]
		private static extern bool IsWow64Process2(IntPtr hProcess, out ushort pProcessMachine, out ushort pNativeMachine);

		[DllImport("kernel32.dll")]
		private static extern IntPtr GetCurrentProcess();

		private static Architecture DetectNativeArchitecture()
		{
			try
			{
				if (IsWow64Process2(GetCurrentProcess(), out var _, out var pNativeMachine))
				{
					return pNativeMachine switch
					{
						43620 => Architecture.Arm64, 
						34404 => Architecture.X64, 
						332 => Architecture.X86, 
						452 => Architecture.Arm, 
						_ => RuntimeInformation.OSArchitecture, 
					};
				}
			}
			catch (Exception ex) when ((ex is EntryPointNotFoundException || ex is DllNotFoundException || ex is BadImageFormatException) ? true : false)
			{
			}
			return RuntimeInformation.OSArchitecture;
		}
	}
	internal static class ParentProcessHelper
	{
		private struct PROCESS_BASIC_INFORMATION
		{
			public IntPtr Reserved1;

			public IntPtr PebBaseAddress;

			public IntPtr Reserved2_0;

			public IntPtr Reserved2_1;

			public IntPtr UniqueProcessId;

			public IntPtr InheritedFromUniqueProcessId;
		}

		public static string GetParentProcessName()
		{
			try
			{
				int parentProcessId = GetParentProcessId();
				if (parentProcessId <= 0)
				{
					return string.Empty;
				}
				using Process process = Process.GetProcessById(parentProcessId);
				return process.ProcessName + ".exe";
			}
			catch
			{
				return string.Empty;
			}
		}

		private static int GetParentProcessId()
		{
			try
			{
				PROCESS_BASIC_INFORMATION processInformation = default;
				using Process process = Process.GetCurrentProcess();
				int returnLength;
				return (int)((NtQueryInformationProcess(process.Handle, 0, ref processInformation, Marshal.SizeOf(processInformation), out returnLength) == 0) ? processInformation.InheritedFromUniqueProcessId.ToInt64() : (-1));
			}
			catch
			{
				return -1;
			}
		}

		[DllImport("ntdll.dll", ExactSpelling = true)]
		[DefaultDllImportSearchPaths(DllImportSearchPath.System32)]
		private static extern int NtQueryInformationProcess(IntPtr processHandle, int processInformationClass, ref PROCESS_BASIC_INFORMATION processInformation, int processInformationLength, out int returnLength);
	}
	internal static class RegistryWriter
	{
		private const string RegistryBasePath = "SOFTWARE\\Microsoft\\StoreInstaller\\Inventory";

		public static void WriteResultKeys(int exitCode, PayloadV1 payload, StoreEventLogger eventLogger)
		{
			if (payload == null || !payload.AutoUpdate)
			{
				return;
			}
			string[] packageFamilyNames = payload.PackageFamilyNames;
			string text = ((packageFamilyNames != null && packageFamilyNames.Length != 0) ? payload.PackageFamilyNames[0] : null);
			if (string.IsNullOrEmpty(text))
			{
				eventLogger?.LogWarning("RegistryWriter: No PFN available in payload; skipping registry write.", 35u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\RegistryWriter.cs", "WriteResultKeys");
				return;
			}
			bool flag = ((exitCode == 0 || exitCode == 3010) ? true : false);
			int num = ((!flag) ? exitCode : 0);
			try
			{
				string text2 = "SOFTWARE\\Microsoft\\StoreInstaller\\Inventory\\" + text;
				using RegistryKey registryKey = Registry.LocalMachine.CreateSubKey(text2, writable: true);
				if (registryKey == null)
				{
					eventLogger?.LogWarning("RegistryWriter: Failed to create registry key at HKLM\\" + text2 + ".", 47u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\RegistryWriter.cs", "WriteResultKeys");
					return;
				}
				registryKey.SetValue("Status", num, RegistryValueKind.DWord);
				if (num == 0)
				{
					try
					{
						Package package = new PackageManager().FindPackages(text).FirstOrDefault();
						if (package != null)
						{
							PackageVersion version = package.Id.Version;
							registryKey.SetValue("Version", $"{version.Major}.{version.Minor}.{version.Build}.{version.Revision}", RegistryValueKind.String);
							registryKey.SetValue("LastUpdatedUTC", DateTime.UtcNow.ToString("yyyy-MM-ddTHH:mm:ssZ", CultureInfo.InvariantCulture), RegistryValueKind.String);
						}
					}
					catch (Exception ex)
					{
						eventLogger?.LogWarning("RegistryWriter: Could not query installed version for " + text + ": " + ex.Message, 68u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\RegistryWriter.cs", "WriteResultKeys");
					}
				}
				string text3 = Assembly.GetEntryAssembly()?.Location ?? string.Empty;
				if (!string.IsNullOrEmpty(text3))
				{
					registryKey.SetValue("SilentUninstall", "\"" + text3 + "\" --silent --uninstall", RegistryValueKind.String);
				}
				else
				{
					eventLogger?.LogWarning("RegistryWriter: Cannot determine exe path; skipping SilentUninstall write.", 79u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\RegistryWriter.cs", "WriteResultKeys");
				}
				eventLogger?.LogInformation($"RegistryWriter: Wrote Status={num}, SilentUninstall for {text}.", 82u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\RegistryWriter.cs", "WriteResultKeys");
			}
			catch (UnauthorizedAccessException)
			{
				eventLogger?.LogWarning("RegistryWriter: Insufficient permissions to write HKLM registry keys.", 86u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\RegistryWriter.cs", "WriteResultKeys");
			}
			catch (Exception exception_Details)
			{
				eventLogger?.LogException("RegistryWriter: Unexpected error writing registry keys.", exception_Details, 90u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\RegistryWriter.cs", "WriteResultKeys");
			}
		}
	}
	public class StoreEventLogger : IDisposable
	{
		internal EventProviderVersionTwo m_provider = new EventProviderVersionTwo(new Guid("ff79a477-c45f-4a52-8ae0-2b324346d4e4"));

		protected System.Diagnostics.Eventing.EventDescriptor StoreErrorMessage;

		protected System.Diagnostics.Eventing.EventDescriptor StoreExceptionMessage;

		protected System.Diagnostics.Eventing.EventDescriptor StoreWarningMessage;

		protected System.Diagnostics.Eventing.EventDescriptor StoreInformationMessage;

		protected System.Diagnostics.Eventing.EventDescriptor StoreVerboseMessage;

		protected virtual void Dispose(bool disposing)
		{
			if (disposing)
			{
				m_provider.Dispose();
			}
		}

		public void Dispose()
		{
			Dispose(disposing: true);
			GC.SuppressFinalize(this);
		}

		public StoreEventLogger()
		{
			StoreErrorMessage = new System.Diagnostics.Eventing.EventDescriptor(1, 0, 16, 2, 0, 1, -9223372036854775807L);
			StoreExceptionMessage = new System.Diagnostics.Eventing.EventDescriptor(2, 0, 16, 3, 0, 2, -9223372036854775807L);
			StoreWarningMessage = new System.Diagnostics.Eventing.EventDescriptor(3, 0, 16, 3, 0, 3, -9223372036854775807L);
			StoreInformationMessage = new System.Diagnostics.Eventing.EventDescriptor(4, 0, 16, 4, 0, 4, -9223372036854775807L);
			StoreVerboseMessage = new System.Diagnostics.Eventing.EventDescriptor(5, 0, 16, 5, 0, 5, -9223372036854775807L);
		}

		private void DebugLog(string Message, uint Line_Number, string File_Name, string Member_Name, int Error_Code = 0, string Exception_Details = "")
		{
		}

		public bool LogError(string Message, int Error_Code = -1, [CallerLineNumber] uint Line_Number = 0u, [CallerFilePath] string File_Name = "", [CallerMemberName] string Function = "")
		{
			if (!m_provider.IsEnabled())
			{
				return true;
			}
			Message = "[PSI] " + Message;
			return m_provider.TemplateStorefrontClientErrorTemplate(ref StoreErrorMessage, Message, Line_Number, File_Name, Function, Error_Code);
		}

		public bool LogException(string Message, Exception Exception_Details, [CallerLineNumber] uint Line_Number = 0u, [CallerFilePath] string File_Name = "", [CallerMemberName] string Function = "")
		{
			if (!m_provider.IsEnabled())
			{
				return true;
			}
			Message = "[PSI] " + Message;
			return m_provider.TemplateStorefrontClientExceptionTemplate(ref StoreExceptionMessage, Message, Line_Number, File_Name, Function, Exception_Details.ToString());
		}

		public bool LogWarning(string Message, [CallerLineNumber] uint Line_Number = 0u, [CallerFilePath] string File_Name = "", [CallerMemberName] string Member_Name = "")
		{
			if (!m_provider.IsEnabled())
			{
				return true;
			}
			Message = "[PSI] " + Message;
			return m_provider.TemplateStorefrontClientTemplate(ref StoreWarningMessage, Message, Line_Number, File_Name, Member_Name);
		}

		public bool LogInformation(string Message, [CallerLineNumber] uint Line_Number = 0u, [CallerFilePath] string File_Name = "", [CallerMemberName] string Member_Name = "")
		{
			if (!m_provider.IsEnabled())
			{
				return true;
			}
			Message = "[PSI] " + Message;
			return m_provider.TemplateStorefrontClientTemplate(ref StoreInformationMessage, Message, Line_Number, File_Name, Member_Name);
		}

		public bool LogVerbose(string Message, [CallerLineNumber] uint Line_Number = 0u, [CallerFilePath] string File_Name = "", [CallerMemberName] string Member_Name = "")
		{
			if (!m_provider.IsEnabled())
			{
				return true;
			}
			Message = "[PSI] " + Message;
			return m_provider.TemplateStorefrontClientTemplate(ref StoreVerboseMessage, Message, Line_Number, File_Name, Member_Name);
		}
	}
	internal class EventProviderVersionTwo : EventProvider
	{
		[StructLayout(LayoutKind.Explicit, Size = 16)]
		private struct EventData
		{
			[FieldOffset(0)]
			internal ulong DataPointer;

			[FieldOffset(8)]
			internal uint Size;

			[FieldOffset(12)]
			internal int Reserved;
		}

		internal EventProviderVersionTwo(Guid id)
			: base(id)
		{
		}

		internal unsafe bool TemplateStorefrontClientErrorTemplate(ref System.Diagnostics.Eventing.EventDescriptor eventDescriptor, string Message, uint Line_Number, string File_Name, string Function, int Error_Code)
		{
			int num = 5;
			bool result = true;
			if (IsEnabled(eventDescriptor.Level, eventDescriptor.Keywords))
			{
				byte* ptr = stackalloc byte[(int)(uint)(sizeof(EventData) * num)];
				EventData* ptr2 = (EventData*)ptr;
				ptr2->Size = (uint)((Message.Length + 1) * 2);
				ptr2[1].DataPointer = (ulong)(&Line_Number);
				ptr2[1].Size = 4u;
				ptr2[2].Size = (uint)((File_Name.Length + 1) * 2);
				ptr2[3].Size = (uint)((Function.Length + 1) * 2);
				ptr2[4].DataPointer = (ulong)(&Error_Code);
				ptr2[4].Size = 4u;
				fixed (char* ptr3 = Message)
				{
					fixed (char* ptr4 = File_Name)
					{
						fixed (char* ptr5 = Function)
						{
							ptr2->DataPointer = (ulong)ptr3;
							ptr2[2].DataPointer = (ulong)ptr4;
							ptr2[3].DataPointer = (ulong)ptr5;
							result = WriteEvent(ref eventDescriptor, num, (IntPtr)ptr);
						}
					}
				}
			}
			return result;
		}

		internal unsafe bool TemplateStorefrontClientExceptionTemplate(ref System.Diagnostics.Eventing.EventDescriptor eventDescriptor, string Message, uint Line_Number, string File_Name, string Function, string Exception_Details)
		{
			int num = 5;
			bool result = true;
			if (IsEnabled(eventDescriptor.Level, eventDescriptor.Keywords))
			{
				byte* ptr = stackalloc byte[(int)(uint)(sizeof(EventData) * num)];
				EventData* ptr2 = (EventData*)ptr;
				ptr2->Size = (uint)((Message.Length + 1) * 2);
				ptr2[1].DataPointer = (ulong)(&Line_Number);
				ptr2[1].Size = 4u;
				ptr2[2].Size = (uint)((File_Name.Length + 1) * 2);
				ptr2[3].Size = (uint)((Function.Length + 1) * 2);
				ptr2[4].Size = (uint)((Exception_Details.Length + 1) * 2);
				fixed (char* ptr3 = Message)
				{
					fixed (char* ptr4 = File_Name)
					{
						fixed (char* ptr5 = Function)
						{
							fixed (char* ptr6 = Exception_Details)
							{
								ptr2->DataPointer = (ulong)ptr3;
								ptr2[2].DataPointer = (ulong)ptr4;
								ptr2[3].DataPointer = (ulong)ptr5;
								ptr2[4].DataPointer = (ulong)ptr6;
								result = WriteEvent(ref eventDescriptor, num, (IntPtr)ptr);
							}
						}
					}
				}
			}
			return result;
		}

		internal unsafe bool TemplateStorefrontClientTemplate(ref System.Diagnostics.Eventing.EventDescriptor eventDescriptor, string Message, uint Line_Number, string File_Name, string Member_Name)
		{
			int num = 4;
			bool result = true;
			if (IsEnabled(eventDescriptor.Level, eventDescriptor.Keywords))
			{
				byte* ptr = stackalloc byte[(int)(uint)(sizeof(EventData) * num)];
				EventData* ptr2 = (EventData*)ptr;
				ptr2->Size = (uint)((Message.Length + 1) * 2);
				ptr2[1].DataPointer = (ulong)(&Line_Number);
				ptr2[1].Size = 4u;
				ptr2[2].Size = (uint)((File_Name.Length + 1) * 2);
				ptr2[3].Size = (uint)((Member_Name.Length + 1) * 2);
				fixed (char* ptr3 = Message)
				{
					fixed (char* ptr4 = File_Name)
					{
						fixed (char* ptr5 = Member_Name)
						{
							ptr2->DataPointer = (ulong)ptr3;
							ptr2[2].DataPointer = (ulong)ptr4;
							ptr2[3].DataPointer = (ulong)ptr5;
							result = WriteEvent(ref eventDescriptor, num, (IntPtr)ptr);
						}
					}
				}
			}
			return result;
		}
	}
	internal static class StorePackageVersionHelper
	{
		private const string StorePackageFamilyName = "Microsoft.WindowsStore_8wekyb3d8bbwe";

		private const string StorePurchaseAppPackageFamilyName = "Microsoft.StorePurchaseApp_8wekyb3d8bbwe";

		public static string TryGetStoreAppVersion(StoreEventLogger eventLogger = null)
		{
			return TryGetPackageVersion("Microsoft.WindowsStore_8wekyb3d8bbwe", eventLogger);
		}

		public static string TryGetPurchaseAppVersion(StoreEventLogger eventLogger = null)
		{
			return TryGetPackageVersion("Microsoft.StorePurchaseApp_8wekyb3d8bbwe", eventLogger);
		}

		private static string TryGetPackageVersion(string packageFamilyName, StoreEventLogger eventLogger)
		{
			try
			{
				Package package = new PackageManager().FindPackagesForUser(string.Empty, packageFamilyName).FirstOrDefault();
				if (package != null)
				{
					PackageVersion version = package.Id.Version;
					return $"{version.Major}.{version.Minor}.{version.Build}.{version.Revision}";
				}
				return string.Empty;
			}
			catch (Exception exception_Details)
			{
				eventLogger?.LogException("StorePackageVersionHelper: failed to read version for " + packageFamilyName, exception_Details, 47u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\StorePackageVersionHelper.cs", "TryGetPackageVersion");
				return string.Empty;
			}
		}
	}
	internal static class UetHelper
	{
		private const string VidPlaceholder = "{{vid}}";

		private const string UetHost = "bat.bing.com";

		private const string AcquisitionUrlTemplate = "https://bat.bing.com/action/0?ti=149009011&ver=2.4&vid={{vid}}&evt=custom&pagetype=cart&ea=begin_checkout";

		private const string DownloadUrlTemplate = "https://bat.bing.com/action/0?ti=149009011&ver=2.4&vid={{vid}}&evt=custom&pagetype=purchase&ea=purchase";

		private const string StorePackageFamilyName = "Microsoft.WindowsStore_8wekyb3d8bbwe";

		private const string UetUserAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/103.0.5060.134 Safari/537.36 Edg/103.0.1264.77 MicrosoftStore/29999.0.1.2";

		private static readonly Version MinimumStoreVersionWithMuidApi = new Version(22606, 605, 0, 0);

		private static readonly HttpClient _httpClient = CreateHttpClient();

		private static readonly SemaphoreSlim _storeWinMdLock = new SemaphoreSlim(1, 1);

		private static readonly SemaphoreSlim _muidLock = new SemaphoreSlim(1, 1);

		private static bool _storeWinMdLoadAttempted;

		private static bool _storeWinMdLoaded;

		private static string _cachedMuid;

		[DllImport("ole32", EntryPoint = "CoCreateInstance", ExactSpelling = true)]
		private unsafe static extern uint CoCreateStoreActionInstance(Guid* rclsid, void* pUnkOuter, uint dwClsContext, Guid* riid, out IStoreActions4 ppv);

		private static HttpClient CreateHttpClient()
		{
			HttpClient httpClient = new HttpClient();
			((IDictionary<string, string>)httpClient.DefaultRequestHeaders).Add("Referer", "https://apps.microsoft.com/?client=psi");
			httpClient.DefaultRequestHeaders.UserAgent.ParseAdd("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/103.0.5060.134 Safari/537.36 Edg/103.0.1264.77 MicrosoftStore/29999.0.1.2");
			return httpClient;
		}

		public static Task SendAcquisitionAsync(string productId, StoreEventLogger logger, Func<bool> loadStoreWinMd)
		{
			return SendAsync("https://bat.bing.com/action/0?ti=149009011&ver=2.4&vid={{vid}}&evt=custom&pagetype=cart&ea=begin_checkout", productId, logger, loadStoreWinMd);
		}

		public static Task SendDownloadAsync(string productId, StoreEventLogger logger, Func<bool> loadStoreWinMd)
		{
			return SendAsync("https://bat.bing.com/action/0?ti=149009011&ver=2.4&vid={{vid}}&evt=custom&pagetype=purchase&ea=purchase", productId, logger, loadStoreWinMd);
		}

		private static async Task SendAsync(string urlTemplate, string productId, StoreEventLogger logger, Func<bool> loadStoreWinMd)
		{
			if (string.IsNullOrEmpty(urlTemplate))
			{
				return;
			}
			try
			{
				await Task.Yield();
				logger?.LogVerbose(string.Format("UET send started: hasVidPlaceholder={0}", urlTemplate.Contains("{{vid}}")), 74u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "SendAsync");
				if (!TryCreateTrustedUetUri(urlTemplate.Replace("{{vid}}", "0"), logger, out var _))
				{
					return;
				}
				if (!(await EnsureStoreWinMdLoadedAsync(loadStoreWinMd, logger).ConfigureAwait(continueOnCapturedContext: false)))
				{
					logger?.LogInformation("UET call skipped: Store WinMD unavailable", 84u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "SendAsync");
					return;
				}
				string text = await GetMuidAsync(logger).ConfigureAwait(continueOnCapturedContext: false);
				if (string.IsNullOrEmpty(text))
				{
					logger?.LogInformation("UET call skipped: MUID unavailable", 91u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "SendAsync");
				}
				else
				{
					if (!TryCreateTrustedUetUri(urlTemplate.Replace("{{vid}}", Uri.EscapeDataString(text)), logger, out var uri2))
					{
						return;
					}
					if (productId != null)
					{
						string text2 = Uri.EscapeDataString(productId);
						if (text2 != null && text2.Length > 0)
						{
							uri2 = new Uri(uri2?.ToString() + "&prodid=" + text2);
						}
					}
					logger?.LogVerbose($"UET request prepared: host={uri2.Host}, path={uri2.AbsolutePath}, muidLength={text.Length}", 106u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "SendAsync");
					HttpResponseMessage httpResponseMessage = await _httpClient.GetAsync(uri2);
					logger?.LogInformation($"UET call completed: {httpResponseMessage.StatusCode}", 109u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "SendAsync");
				}
			}
			catch (Exception exception_Details)
			{
				logger?.LogException("UET call failed (non-blocking)", exception_Details, 113u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "SendAsync");
			}
		}

		private static bool TryCreateTrustedUetUri(string url, StoreEventLogger logger, out Uri uri)
		{
			uri = null;
			if (!Uri.TryCreate(url, UriKind.Absolute, out var result))
			{
				logger?.LogInformation("UET call skipped: invalid URI", 123u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "TryCreateTrustedUetUri");
				return false;
			}
			if (!string.Equals(result.Scheme, Uri.UriSchemeHttps, StringComparison.OrdinalIgnoreCase) || !string.Equals(result.Host, "bat.bing.com", StringComparison.OrdinalIgnoreCase))
			{
				logger?.LogInformation("UET call skipped: untrusted destination: scheme=" + result.Scheme + ", host=" + result.Host, 130u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "TryCreateTrustedUetUri");
				return false;
			}
			uri = result;
			return true;
		}

		private static async Task<bool> EnsureStoreWinMdLoadedAsync(Func<bool> loadStoreWinMd, StoreEventLogger logger)
		{
			if (_storeWinMdLoadAttempted)
			{
				logger?.LogVerbose($"Store WinMD load already attempted: loaded={_storeWinMdLoaded}", 142u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "EnsureStoreWinMdLoadedAsync");
				return _storeWinMdLoaded;
			}
			await _storeWinMdLock.WaitAsync().ConfigureAwait(continueOnCapturedContext: false);
			try
			{
				if (!_storeWinMdLoadAttempted)
				{
					_storeWinMdLoadAttempted = true;
					_storeWinMdLoaded = loadStoreWinMd();
					logger?.LogVerbose($"Store WinMD load completed: loaded={_storeWinMdLoaded}", 154u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "EnsureStoreWinMdLoadedAsync");
				}
				return _storeWinMdLoaded;
			}
			catch (Exception exception_Details)
			{
				logger?.LogException("Unable to load Store WinMD for UET", exception_Details, 161u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "EnsureStoreWinMdLoadedAsync");
				return false;
			}
			finally
			{
				_storeWinMdLock.Release();
			}
		}

		private static async Task<string> GetMuidAsync(StoreEventLogger logger)
		{
			if (_cachedMuid != null)
			{
				return _cachedMuid;
			}
			await _muidLock.WaitAsync().ConfigureAwait(continueOnCapturedContext: false);
			try
			{
				if (_cachedMuid != null)
				{
					return _cachedMuid;
				}
				Package package = new PackageManager().FindPackagesForUser(string.Empty, "Microsoft.WindowsStore_8wekyb3d8bbwe").FirstOrDefault();
				if (package == null)
				{
					logger?.LogInformation("Store package not found, skipping MUID retrieval for UET", 195u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "GetMuidAsync");
					return null;
				}
				Version version = new Version(package.Id.Version.Major, package.Id.Version.Minor, package.Id.Version.Build, package.Id.Version.Revision);
				logger?.LogVerbose($"Store package found for MUID retrieval: version={version}", 204u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "GetMuidAsync");
				if (version < MinimumStoreVersionWithMuidApi)
				{
					logger?.LogInformation($"Store version {version} is below the minimum required version {MinimumStoreVersionWithMuidApi}, skipping MUID retrieval for UET", 208u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "GetMuidAsync");
					return null;
				}
				try
				{
					logger?.LogVerbose("Creating IStoreActions4 COM instance for MUID retrieval", 215u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "GetMuidAsync");
					IStoreActions4 val = CreateStoreActions4(logger);
					logger?.LogVerbose("Calling IStoreActions4.GetMuidAsync for UET", 217u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "GetMuidAsync");
					string text = await val.GetMuidAsync();
					if (string.IsNullOrEmpty(text))
					{
						logger?.LogInformation("MUID returned by Store was empty", 221u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "GetMuidAsync");
						return null;
					}
					_cachedMuid = text;
					logger?.LogInformation($"MUID retrieved for UET tracking: length={text.Length}", 226u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "GetMuidAsync");
					return _cachedMuid;
				}
				catch (COMException exception_Details)
				{
					logger?.LogException("COM exception while calling GetMuidAsync, skipping UET", exception_Details, 231u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "GetMuidAsync");
					return null;
				}
				catch (Exception exception_Details2)
				{
					logger?.LogException("Exception while calling GetMuidAsync, skipping UET", exception_Details2, 236u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "GetMuidAsync");
					return null;
				}
			}
			finally
			{
				_muidLock.Release();
			}
		}

		private unsafe static IStoreActions4 CreateStoreActions4(StoreEventLogger logger)
		{
			Guid guid = new Guid(504014444, 30328, 19644, 169, 34, 192, 246, 185, 203, 28, 119);
			Guid guid2 = new Guid(2816717521u, 24468, 19598, 182, 160, 45, 31, 142, 156, 59, 90);
			logger?.LogVerbose($"CoCreate IStoreActions4: clsid={guid}, iid={guid2}", 253u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\UetHelper.cs", "CreateStoreActions4");
			return ComMarshaller.CreateInstanceFromLocalServer<IStoreActions4>(guid, guid2, CoCreateStoreActionInstance);
		}
	}
	internal static class UriBuilderExtensions
	{
		public static UriBuilder AddQueryParams(this UriBuilder builder, IEnumerable<KeyValuePair<string, string>> queryParams)
		{
			if (queryParams == null)
			{
				throw new ArgumentNullException("queryParams");
			}
			if (!queryParams.Any())
			{
				return builder;
			}
			IEnumerable<string> values = queryParams.Select((KeyValuePair<string, string> kv) => Uri.EscapeDataString(kv.Key) + "=" + Uri.EscapeDataString(kv.Value ?? string.Empty));
			string text = string.Join("&", values);
			if (string.IsNullOrEmpty(builder.Query) || builder.Query.Length == 1)
			{
				builder.Query = text;
			}
			else
			{
				builder.Query = builder.Query.TrimStart('?').TrimEnd('&') + "&" + text;
			}
			return builder;
		}
	}
	internal static class UriRedactor
	{
		private const string NullPlaceholder = "<null>";

		public static string RedactQuery(Uri uri)
		{
			if ((object)uri != null)
			{
				return uri.GetLeftPart(UriPartial.Path);
			}
			return "<null>";
		}

		public static string RedactInvalidUriString(string uriString)
		{
			if (string.IsNullOrEmpty(uriString))
			{
				return "<null>";
			}
			int num = uriString.IndexOfAny(new char[2] { '?', '#' });
			if (num >= 0)
			{
				return uriString.Substring(0, num) + "...";
			}
			return uriString;
		}
	}
	internal static class WindowsUpdateStatusHelper
	{
		private const string WindowsUpdatePolicyKey = "SOFTWARE\\Policies\\Microsoft\\Windows\\WindowsUpdate";

		private const string DoNotConnectValueName = "DoNotConnectToWindowsUpdateInternetLocations";

		private const string WuauservServiceKey = "SYSTEM\\CurrentControlSet\\Services\\wuauserv";

		private const string ServiceStartValueName = "Start";

		private const int ServiceStartDisabled = 4;

		public static bool IsWindowsUpdateServiceEnabled(StoreEventLogger eventLogger = null)
		{
			if (!IsBlockedByPolicy(eventLogger))
			{
				return !IsServiceDisabled(eventLogger);
			}
			return false;
		}

		public static bool IsBlockedByPolicy(StoreEventLogger eventLogger = null)
		{
			try
			{
				using RegistryKey registryKey = RegistryKey.OpenBaseKey(RegistryHive.LocalMachine, RegistryView.Registry64);
				using RegistryKey registryKey2 = registryKey.OpenSubKey("SOFTWARE\\Policies\\Microsoft\\Windows\\WindowsUpdate");
				object obj = registryKey2?.GetValue("DoNotConnectToWindowsUpdateInternetLocations");
				if (obj is int && (int)obj != 0)
				{
					return true;
				}
				using RegistryKey registryKey3 = RegistryKey.OpenBaseKey(RegistryHive.LocalMachine, RegistryView.Registry32);
				using RegistryKey registryKey4 = registryKey3.OpenSubKey("SOFTWARE\\Policies\\Microsoft\\Windows\\WindowsUpdate");
				return registryKey4?.GetValue("DoNotConnectToWindowsUpdateInternetLocations") is int num && num != 0;
			}
			catch (Exception exception_Details)
			{
				eventLogger?.LogException("WindowsUpdateStatusHelper: failed to read WU policy", exception_Details, 63u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\WindowsUpdateStatusHelper.cs", "IsBlockedByPolicy");
				return false;
			}
		}

		private static bool IsServiceDisabled(StoreEventLogger eventLogger)
		{
			try
			{
				using RegistryKey registryKey = RegistryKey.OpenBaseKey(RegistryHive.LocalMachine, RegistryView.Registry64);
				using RegistryKey registryKey2 = registryKey.OpenSubKey("SYSTEM\\CurrentControlSet\\Services\\wuauserv");
				return registryKey2?.GetValue("Start") is int num && num == 4;
			}
			catch (Exception exception_Details)
			{
				eventLogger?.LogException("WindowsUpdateStatusHelper: failed to read wuauserv Start", exception_Details, 78u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Helpers\\WindowsUpdateStatusHelper.cs", "IsServiceDisabled");
				return false;
			}
		}
	}
}
namespace StoreInstaller.Converters
{
	internal class CollapsedToHiddenConverter : IValueConverter
	{
		public object Convert(object value, Type targetType, object parameter, CultureInfo culture)
		{
			if (!(value is Visibility visibility))
			{
				return DependencyProperty.UnsetValue;
			}
			return (visibility == Visibility.Collapsed) ? Visibility.Hidden : visibility;
		}

		public object ConvertBack(object value, Type targetType, object parameter, CultureInfo culture)
		{
			throw new NotImplementedException();
		}
	}
	internal class NullVisibilityConverter : IValueConverter
	{
		public bool IsInverted { get; set; }

		public object Convert(object value, Type targetType, object parameter, CultureInfo culture)
		{
			bool flag = value == null;
			if (IsInverted)
			{
				flag = !flag;
			}
			return (!flag) ? Visibility.Collapsed : Visibility.Visible;
		}

		public object ConvertBack(object value, Type targetType, object parameter, CultureInfo culture)
		{
			throw new NotImplementedException();
		}
	}
	internal class RoundedRectClipConverter : IMultiValueConverter
	{
		public object Convert(object[] values, Type targetType, object parameter, CultureInfo culture)
		{
			if (values.Length == 2 && values[0] is double width && values[1] is double height)
			{
				double num = ((parameter is double num2) ? num2 : 2.0);
				return new RectangleGeometry(new System.Windows.Rect(0.0, 0.0, width, height), num, num);
			}
			return DependencyProperty.UnsetValue;
		}

		public object[] ConvertBack(object value, Type[] targetTypes, object parameter, CultureInfo culture)
		{
			throw new NotImplementedException();
		}
	}
}
namespace StoreInstaller.Controls
{
	public class Button : System.Windows.Controls.Button
	{
		public static readonly DependencyProperty AppearanceProperty = DependencyProperty.Register("Appearance", typeof(ControlAppearance), typeof(Button), new PropertyMetadata(ControlAppearance.Primary));

		public static readonly DependencyProperty MouseOverBackgroundProperty = DependencyProperty.Register("MouseOverBackground", typeof(Brush), typeof(Button), new PropertyMetadata(Border.BackgroundProperty.DefaultMetadata.DefaultValue));

		public static readonly DependencyProperty MouseOverBorderBrushProperty = DependencyProperty.Register("MouseOverBorderBrush", typeof(Brush), typeof(Button), new PropertyMetadata(Border.BorderBrushProperty.DefaultMetadata.DefaultValue));

		public static readonly DependencyProperty PressedForegroundProperty = DependencyProperty.Register("PressedForeground", typeof(Brush), typeof(Button), new FrameworkPropertyMetadata(SystemColors.ControlTextBrush, FrameworkPropertyMetadataOptions.Inherits));

		public static readonly DependencyProperty PressedBackgroundProperty = DependencyProperty.Register("PressedBackground", typeof(Brush), typeof(Button), new PropertyMetadata(Border.BackgroundProperty.DefaultMetadata.DefaultValue));

		public static readonly DependencyProperty PressedBorderBrushProperty = DependencyProperty.Register("PressedBorderBrush", typeof(Brush), typeof(Button), new PropertyMetadata(Border.BorderBrushProperty.DefaultMetadata.DefaultValue));

		public static readonly DependencyProperty CornerRadiusProperty = DependencyProperty.Register("CornerRadius", typeof(CornerRadius), typeof(Button), new FrameworkPropertyMetadata(default(CornerRadius), FrameworkPropertyMetadataOptions.AffectsMeasure | FrameworkPropertyMetadataOptions.AffectsRender));

		[Bindable(true)]
		[Category("Appearance")]
		public ControlAppearance Appearance
		{
			get
			{
				return (ControlAppearance)GetValue(AppearanceProperty);
			}
			set
			{
				SetValue(AppearanceProperty, value);
			}
		}

		[Bindable(true)]
		[Category("Appearance")]
		public Brush MouseOverBackground
		{
			get
			{
				return (Brush)GetValue(MouseOverBackgroundProperty);
			}
			set
			{
				SetValue(MouseOverBackgroundProperty, value);
			}
		}

		[Bindable(true)]
		[Category("Appearance")]
		public Brush MouseOverBorderBrush
		{
			get
			{
				return (Brush)GetValue(MouseOverBorderBrushProperty);
			}
			set
			{
				SetValue(MouseOverBorderBrushProperty, value);
			}
		}

		[Bindable(true)]
		[Category("Appearance")]
		public Brush PressedForeground
		{
			get
			{
				return (Brush)GetValue(PressedForegroundProperty);
			}
			set
			{
				SetValue(PressedForegroundProperty, value);
			}
		}

		[Bindable(true)]
		[Category("Appearance")]
		public Brush PressedBackground
		{
			get
			{
				return (Brush)GetValue(PressedBackgroundProperty);
			}
			set
			{
				SetValue(PressedBackgroundProperty, value);
			}
		}

		[Bindable(true)]
		[Category("Appearance")]
		public Brush PressedBorderBrush
		{
			get
			{
				return (Brush)GetValue(PressedBorderBrushProperty);
			}
			set
			{
				SetValue(PressedBorderBrushProperty, value);
			}
		}

		public CornerRadius CornerRadius
		{
			get
			{
				return (CornerRadius)GetValue(CornerRadiusProperty);
			}
			set
			{
				SetValue(CornerRadiusProperty, value);
			}
		}
	}
	public class ClientAreaBorder : Border
	{
		private bool _borderBrushApplied;

		private Window _oldWindow;

		private static Thickness? _paddedBorderThickness;

		private static Thickness? _resizeFrameBorderThickness;

		private static Thickness? _windowChromeNonClientFrameThickness;

		public ApplicationTheme ApplicationTheme { get; set; }

		public Thickness PaddedBorderThickness
		{
			get
			{
				Thickness? paddedBorderThickness = _paddedBorderThickness;
				if (paddedBorderThickness.HasValue)
				{
					return _paddedBorderThickness.Value;
				}
				int systemMetrics = User32.GetSystemMetrics(92);
				(double factorX, double factorY) dpi = GetDpi();
				double item = dpi.factorX;
				double item2 = dpi.factorY;
				System.Windows.Size size = new System.Windows.Size(systemMetrics, systemMetrics);
				System.Windows.Size size2 = new System.Windows.Size(size.Width / item, size.Height / item2);
				_paddedBorderThickness = new Thickness(size2.Width, size2.Height, size2.Width, size2.Height);
				return _paddedBorderThickness.Value;
			}
		}

		public Thickness ResizeFrameBorderThickness
		{
			get
			{
				Thickness valueOrDefault = _resizeFrameBorderThickness.GetValueOrDefault();
				if (!_resizeFrameBorderThickness.HasValue)
				{
					valueOrDefault = new Thickness(SystemParameters.ResizeFrameVerticalBorderWidth, SystemParameters.ResizeFrameHorizontalBorderHeight, SystemParameters.ResizeFrameVerticalBorderWidth, SystemParameters.ResizeFrameHorizontalBorderHeight);
					_resizeFrameBorderThickness = valueOrDefault;
					return valueOrDefault;
				}
				return valueOrDefault;
			}
		}

		public Thickness WindowChromeNonClientFrameThickness
		{
			get
			{
				Thickness thickness = _windowChromeNonClientFrameThickness.GetValueOrDefault();
				if (!_windowChromeNonClientFrameThickness.HasValue)
				{
					thickness = new Thickness(ResizeFrameBorderThickness.Left + PaddedBorderThickness.Left, ResizeFrameBorderThickness.Top + PaddedBorderThickness.Top, ResizeFrameBorderThickness.Right + PaddedBorderThickness.Right, ResizeFrameBorderThickness.Bottom + PaddedBorderThickness.Bottom);
					_windowChromeNonClientFrameThickness = thickness;
					return thickness;
				}
				return thickness;
			}
		}

		public ClientAreaBorder()
		{
			ApplicationTheme = ApplicationThemeManager.GetAppTheme();
			ApplicationThemeManager.Changed += OnThemeChanged;
		}

		private void OnThemeChanged(ApplicationTheme currentApplicationTheme, Color systemAccent)
		{
			ApplicationTheme = currentApplicationTheme;
			if (_borderBrushApplied && _oldWindow != null)
			{
				ApplyDefaultWindowBorder();
			}
		}

		protected override void OnVisualParentChanged(DependencyObject oldParent)
		{
			base.OnVisualParentChanged(oldParent);
			Window oldWindow = _oldWindow;
			if (oldWindow != null)
			{
				oldWindow.StateChanged -= OnWindowStateChanged;
				oldWindow.Closing -= OnWindowClosing;
			}
			Window window = Window.GetWindow(this);
			if (window != null)
			{
				window.StateChanged -= OnWindowStateChanged;
				window.StateChanged += OnWindowStateChanged;
				window.Closing += OnWindowClosing;
			}
			_oldWindow = window;
			ApplyDefaultWindowBorder();
		}

		private void OnWindowClosing(object sender, CancelEventArgs e)
		{
			ApplicationThemeManager.Changed -= OnThemeChanged;
			if (_oldWindow != null)
			{
				_oldWindow.Closing -= OnWindowClosing;
			}
		}

		private void OnWindowStateChanged(object sender, EventArgs e)
		{
			if (sender is Window window)
			{
				Thickness padding = ((window.WindowState != WindowState.Maximized) ? default(Thickness) : WindowChromeNonClientFrameThickness);
				Padding = padding;
			}
		}

		private void ApplyDefaultWindowBorder()
		{
			if (!Utilities.IsOSWindows11OrNewer && _oldWindow != null)
			{
				_borderBrushApplied = true;
				_oldWindow.BorderThickness = new Thickness(1.0);
				_oldWindow.BorderBrush = new SolidColorBrush((ApplicationTheme == ApplicationTheme.Light) ? Color.FromArgb(byte.MaxValue, 122, 122, 122) : Color.FromArgb(byte.MaxValue, 58, 58, 58));
			}
		}

		private (double factorX, double factorY) GetDpi()
		{
			PresentationSource presentationSource = PresentationSource.FromVisual(this);
			if (presentationSource != null)
			{
				return (factorX: presentationSource.CompositionTarget.TransformToDevice.M11, factorY: presentationSource.CompositionTarget.TransformToDevice.M22);
			}
			DisplayDpi systemDpi = DpiHelper.GetSystemDpi();
			return (factorX: systemDpi.DpiScaleX, factorY: systemDpi.DpiScaleY);
		}
	}
	public enum ControlAppearance
	{
		Primary,
		Secondary,
		Dark,
		Light
	}
	public class FontIcon : IconElement
	{
		public static readonly DependencyProperty FontFamilyProperty = DependencyProperty.Register("FontFamily", typeof(FontFamily), typeof(FontIcon), new FrameworkPropertyMetadata(SystemFonts.MessageFontFamily, OnFontFamilyChanged));

		public static readonly DependencyProperty FontSizeProperty = TextElement.FontSizeProperty.AddOwner(typeof(FontIcon), new FrameworkPropertyMetadata(SystemFonts.MessageFontSize, FrameworkPropertyMetadataOptions.Inherits, OnFontSizeChanged));

		public static readonly DependencyProperty FontStyleProperty = DependencyProperty.Register("FontStyle", typeof(FontStyle), typeof(FontIcon), new FrameworkPropertyMetadata(FontStyles.Normal, OnFontStyleChanged));

		public static readonly DependencyProperty FontWeightProperty = DependencyProperty.Register("FontWeight", typeof(FontWeight), typeof(FontIcon), new FrameworkPropertyMetadata(FontWeights.Normal, OnFontWeightChanged));

		public static readonly DependencyProperty GlyphProperty = DependencyProperty.Register("Glyph", typeof(string), typeof(FontIcon), new FrameworkPropertyMetadata(string.Empty, OnGlyphChanged));

		protected TextBlock TextBlock;

		[Bindable(true)]
		[Category("Appearance")]
		[Localizability(LocalizationCategory.Font)]
		public FontFamily FontFamily
		{
			get
			{
				return (FontFamily)GetValue(FontFamilyProperty);
			}
			set
			{
				SetValue(FontFamilyProperty, value);
			}
		}

		[TypeConverter(typeof(FontSizeConverter))]
		[Bindable(true)]
		[Category("Appearance")]
		[Localizability(LocalizationCategory.None)]
		public double FontSize
		{
			get
			{
				return (double)GetValue(FontSizeProperty);
			}
			set
			{
				SetValue(FontSizeProperty, value);
			}
		}

		[Bindable(true)]
		[Category("Appearance")]
		public FontStyle FontStyle
		{
			get
			{
				return (FontStyle)GetValue(FontStyleProperty);
			}
			set
			{
				SetValue(FontStyleProperty, value);
			}
		}

		[Bindable(true)]
		[Category("Appearance")]
		public FontWeight FontWeight
		{
			get
			{
				return (FontWeight)GetValue(FontWeightProperty);
			}
			set
			{
				SetValue(FontWeightProperty, value);
			}
		}

		public string Glyph
		{
			get
			{
				return (string)GetValue(GlyphProperty);
			}
			set
			{
				SetValue(GlyphProperty, value);
			}
		}

		protected override UIElement InitializeChildren()
		{
			if (VisualParent != null)
			{
				FontSize = TextElement.GetFontSize(VisualParent);
			}
			if (FontSize.Equals(SystemFonts.MessageFontSize))
			{
				SetResourceReference(FontSizeProperty, "DefaultIconFontSize");
			}
			TextBlock = new TextBlock
			{
				Style = null,
				HorizontalAlignment = HorizontalAlignment.Stretch,
				VerticalAlignment = VerticalAlignment.Center,
				TextAlignment = TextAlignment.Center,
				FontFamily = FontFamily,
				FontSize = FontSize,
				FontStyle = FontStyle,
				FontWeight = FontWeight,
				Text = Glyph,
				Visibility = Visibility.Visible,
				Focusable = false
			};
			Focusable = false;
			return TextBlock;
		}

		private static void OnFontFamilyChanged(DependencyObject d, DependencyPropertyChangedEventArgs e)
		{
			FontIcon fontIcon = (FontIcon)d;
			if (fontIcon.TextBlock != null)
			{
				fontIcon.TextBlock.FontFamily = (FontFamily)e.NewValue;
			}
		}

		private static void OnFontSizeChanged(DependencyObject d, DependencyPropertyChangedEventArgs e)
		{
			FontIcon fontIcon = (FontIcon)d;
			if (fontIcon.TextBlock != null)
			{
				fontIcon.TextBlock.FontSize = (double)e.NewValue;
			}
		}

		private static void OnFontStyleChanged(DependencyObject d, DependencyPropertyChangedEventArgs e)
		{
			FontIcon fontIcon = (FontIcon)d;
			if (fontIcon.TextBlock != null)
			{
				fontIcon.TextBlock.FontStyle = (FontStyle)e.NewValue;
			}
		}

		private static void OnFontWeightChanged(DependencyObject d, DependencyPropertyChangedEventArgs e)
		{
			FontIcon fontIcon = (FontIcon)d;
			if (fontIcon.TextBlock != null)
			{
				fontIcon.TextBlock.FontWeight = (FontWeight)e.NewValue;
			}
		}

		private static void OnGlyphChanged(DependencyObject d, DependencyPropertyChangedEventArgs e)
		{
			FontIcon fontIcon = (FontIcon)d;
			if (fontIcon.TextBlock != null)
			{
				fontIcon.TextBlock.Text = (string)e.NewValue;
			}
		}
	}
	public abstract class IconElement : FrameworkElement
	{
		public static readonly DependencyProperty ForegroundProperty;

		private Grid _layoutRoot;

		[Bindable(true)]
		[Category("Appearance")]
		public Brush Foreground
		{
			get
			{
				return (Brush)GetValue(ForegroundProperty);
			}
			set
			{
				SetValue(ForegroundProperty, value);
			}
		}

		protected override int VisualChildrenCount => 1;

		static IconElement()
		{
			ForegroundProperty = TextElement.ForegroundProperty.AddOwner(typeof(IconElement), new FrameworkPropertyMetadata(SystemColors.ControlTextBrush, FrameworkPropertyMetadataOptions.Inherits, (DependencyObject d, DependencyPropertyChangedEventArgs args) =>
			{
				((IconElement)d).OnForegroundPropertyChanged(args);
			}));
			UIElement.FocusableProperty.OverrideMetadata(typeof(IconElement), new FrameworkPropertyMetadata(false));
			KeyboardNavigation.IsTabStopProperty.OverrideMetadata(typeof(IconElement), new FrameworkPropertyMetadata(false));
		}

		protected abstract UIElement InitializeChildren();

		protected virtual void OnForegroundPropertyChanged(DependencyPropertyChangedEventArgs args)
		{
		}

		private void EnsureLayoutRoot()
		{
			if (_layoutRoot == null)
			{
				_layoutRoot = new Grid
				{
					Background = Brushes.Transparent,
					SnapsToDevicePixels = true
				};
				_layoutRoot.Children.Add(InitializeChildren());
				AddVisualChild(_layoutRoot);
			}
		}

		protected override Visual GetVisualChild(int index)
		{
			if (index != 0)
			{
				throw new ArgumentOutOfRangeException("index");
			}
			EnsureLayoutRoot();
			return _layoutRoot;
		}

		protected override System.Windows.Size MeasureOverride(System.Windows.Size availableSize)
		{
			EnsureLayoutRoot();
			_layoutRoot.Measure(availableSize);
			return _layoutRoot.DesiredSize;
		}

		protected override System.Windows.Size ArrangeOverride(System.Windows.Size finalSize)
		{
			EnsureLayoutRoot();
			_layoutRoot.Arrange(new System.Windows.Rect(default, finalSize));
			return finalSize;
		}
	}
	internal class TitleBarButton : Button
	{
		public static readonly DependencyProperty ButtonTypeProperty = DependencyProperty.Register("ButtonType", typeof(TitleBarButtonType), typeof(TitleBarButton), new PropertyMetadata(TitleBarButtonType.Unknown, ButtonTypePropertyCallback));

		public static readonly DependencyProperty ButtonsForegroundProperty = DependencyProperty.Register("ButtonsForeground", typeof(Brush), typeof(TitleBarButton), new FrameworkPropertyMetadata(SystemColors.ControlTextBrush, FrameworkPropertyMetadataOptions.Inherits));

		public static readonly DependencyProperty ApplicationThemeProperty = DependencyProperty.Register("ApplicationTheme", typeof(ApplicationTheme), typeof(TitleBarButton), new PropertyMetadata(ApplicationTheme.Unknown));

		public static readonly DependencyProperty MouseOverButtonsForegroundProperty = DependencyProperty.Register("MouseOverButtonsForeground", typeof(Brush), typeof(TitleBarButton), new FrameworkPropertyMetadata(null, FrameworkPropertyMetadataOptions.Inherits));

		public static readonly DependencyProperty RenderButtonsForegroundProperty = DependencyProperty.Register("RenderButtonsForeground", typeof(Brush), typeof(TitleBarButton), new FrameworkPropertyMetadata(SystemColors.ControlTextBrush, FrameworkPropertyMetadataOptions.Inherits));

		private User32.WM_NCHITTEST _returnValue;

		private Brush _defaultBackgroundBrush = Brushes.Transparent;

		public ApplicationTheme ApplicationTheme
		{
			get
			{
				return (ApplicationTheme)GetValue(ApplicationThemeProperty);
			}
			set
			{
				SetValue(ApplicationThemeProperty, value);
			}
		}

		public TitleBarButtonType ButtonType
		{
			get
			{
				return (TitleBarButtonType)GetValue(ButtonTypeProperty);
			}
			set
			{
				SetValue(ButtonTypeProperty, value);
			}
		}

		public Brush ButtonsForeground
		{
			get
			{
				return (Brush)GetValue(ButtonsForegroundProperty);
			}
			set
			{
				SetValue(ButtonsForegroundProperty, value);
			}
		}

		public Brush? MouseOverButtonsForeground
		{
			get
			{
				return (Brush)GetValue(MouseOverButtonsForegroundProperty);
			}
			set
			{
				SetValue(MouseOverButtonsForegroundProperty, value);
			}
		}

		public Brush RenderButtonsForeground
		{
			get
			{
				return (Brush)GetValue(RenderButtonsForegroundProperty);
			}
			set
			{
				SetValue(RenderButtonsForegroundProperty, value);
			}
		}

		public bool IsHovered { get; private set; }

		protected override void OnInitialized(EventArgs e)
		{
			base.OnInitialized(e);
			ApplicationTheme = ApplicationThemeManager.GetAppTheme();
			ApplicationThemeManager.Changed += OnThemeChanged;
		}

		private void OnThemeChanged(ApplicationTheme currentApplicationTheme, Color systemAccent)
		{
			ApplicationTheme = currentApplicationTheme;
		}

		public TitleBarButton()
		{
			Loaded += TitleBarButton_Loaded;
			Unloaded += TitleBarButton_Unloaded;
		}

		private void TitleBarButton_Unloaded(object sender, RoutedEventArgs e)
		{
			DependencyPropertyDescriptor.FromProperty(ButtonsForegroundProperty, typeof(Brush)).RemoveValueChanged(this, OnButtonsForegroundChanged);
		}

		private void TitleBarButton_Loaded(object sender, RoutedEventArgs e)
		{
			DependencyPropertyDescriptor.FromProperty(ButtonsForegroundProperty, typeof(Brush)).AddValueChanged(this, OnButtonsForegroundChanged);
		}

		private void OnButtonsForegroundChanged(object sender, EventArgs e)
		{
			SetCurrentValue(RenderButtonsForegroundProperty, IsHovered ? MouseOverButtonsForeground : ButtonsForeground);
		}

		public void Hover()
		{
			if (!IsHovered)
			{
				Background = MouseOverBackground;
				if (MouseOverButtonsForeground != null)
				{
					RenderButtonsForeground = MouseOverButtonsForeground;
				}
				IsHovered = true;
			}
		}

		public void RemoveHover()
		{
			if (IsHovered)
			{
				Background = _defaultBackgroundBrush;
				RenderButtonsForeground = ButtonsForeground;
				IsHovered = false;
			}
		}

		public void InvokeClick()
		{
			if (new ButtonAutomationPeer(this).GetPattern(PatternInterface.Invoke) is IInvokeProvider invokeProvider)
			{
				invokeProvider.Invoke();
			}
		}

		private void UpdateReturnValue(TitleBarButtonType buttonType)
		{
			_returnValue = buttonType switch
			{
				TitleBarButtonType.Unknown => User32.WM_NCHITTEST.HTNOWHERE, 
				TitleBarButtonType.Minimize => User32.WM_NCHITTEST.HTMINBUTTON, 
				TitleBarButtonType.Close => User32.WM_NCHITTEST.HTCLOSE, 
				_ => throw new ArgumentOutOfRangeException("buttonType", buttonType, null), 
			};
		}

		private static void ButtonTypePropertyCallback(DependencyObject d, DependencyPropertyChangedEventArgs e)
		{
			((TitleBarButton)d).UpdateReturnValue((TitleBarButtonType)e.NewValue);
		}
	}
	public enum TitleBarButtonType
	{
		Unknown,
		Minimize,
		Close
	}
}
namespace StoreInstaller.Behaviors
{
	internal static class TextBlockBehavior
	{
		public static DependencyProperty MaxLinesProperty = DependencyProperty.RegisterAttached("MaxLines", typeof(double), typeof(TextBlockBehavior), new UIPropertyMetadata(OnMaxLinesPropertyChange));

		public static double GetMaxLines(TextBlock textBlock)
		{
			return (double)textBlock.GetValue(MaxLinesProperty);
		}

		public static void SetMaxLines(TextBlock textBlock, double value)
		{
			textBlock.SetValue(MaxLinesProperty, value);
		}

		private static void OnMaxLinesPropertyChange(DependencyObject d, DependencyPropertyChangedEventArgs e)
		{
			if (d is TextBlock textBlock)
			{
				if (e.NewValue == DependencyProperty.UnsetValue || !(e.NewValue is double num))
				{
					textBlock.ClearValue(FrameworkElement.MaxHeightProperty);
				}
				else
				{
					textBlock.MaxHeight = num * textBlock.FontSize * textBlock.FontFamily.LineSpacing;
				}
			}
		}
	}
}
namespace StoreInstaller.Acquisition
{
	internal static class AppInstallTrackingClient
	{
		private const string AppServiceName = "microsoft-appinstalltracking";

		private const string PurchaseAppPackageFamilyName = "Microsoft.StorePurchaseApp_8wekyb3d8bbwe";

		private const string CommandKey = "Command";

		private const string KindKey = "Kind";

		private const string SourceKey = "Source";

		private const string PackageFamilyNameKey = "PackageFamilyName";

		private const string ProductIdKey = "ProductId";

		private const string TrackAppInstallCommand = "TrackAppInstall";

		private const string StatusKey = "Status";

		private const string ErrorKey = "Error";

		private const string StatusSuccess = "Success";

		private const int KindPackaged = 0;

		private const int KindUnpackaged = 1;

		private const int SourcePsi = 2;

		public static Task TrackPackagedInstallAsync(string packageFamilyName, string productId, StoreEventLogger eventLogger)
		{
			return TrackInstallAsync(productId, packageFamilyName, 0, eventLogger);
		}

		public static Task TrackUnpackagedInstallAsync(string productId, StoreEventLogger eventLogger)
		{
			return TrackInstallAsync(productId, null, 1, eventLogger);
		}

		private static async Task TrackInstallAsync(string productId, string packageFamilyName, int kind, StoreEventLogger eventLogger)
		{
			if (string.IsNullOrEmpty(productId))
			{
				return;
			}
			try
			{
				if (kind == 0 && string.IsNullOrEmpty(packageFamilyName))
				{
					eventLogger.LogWarning("AppInstallTracking: Skipping packaged install tracking because the package family name is empty.", 83u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\AppInstallTrackingClient.cs", "TrackInstallAsync");
					return;
				}
				using AppServiceConnection connection = new AppServiceConnection();
				connection.AppServiceName = "microsoft-appinstalltracking";
				connection.PackageFamilyName = "Microsoft.StorePurchaseApp_8wekyb3d8bbwe";
				AppServiceConnectionStatus appServiceConnectionStatus = await connection.OpenAsync();
				if (appServiceConnectionStatus != AppServiceConnectionStatus.Success)
				{
					eventLogger.LogWarning($"AppInstallTracking: Failed to connect to AppService (status={appServiceConnectionStatus})", 95u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\AppInstallTrackingClient.cs", "TrackInstallAsync");
					return;
				}
				ValueSet valueSet = new ValueSet
				{
					["Command"] = "TrackAppInstall",
					["Kind"] = kind,
					["Source"] = 2,
					["ProductId"] = productId
				};
				if (!string.IsNullOrEmpty(packageFamilyName))
				{
					((IDictionary<string, object>)valueSet)["PackageFamilyName"] = packageFamilyName;
				}
				AppServiceResponse appServiceResponse = await connection.SendMessageAsync(valueSet);
				if (appServiceResponse.Status != AppServiceResponseStatus.Success)
				{
					eventLogger.LogWarning($"AppInstallTracking: SendMessage failed (status={appServiceResponse.Status})", 117u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\AppInstallTrackingClient.cs", "TrackInstallAsync");
					return;
				}
				ValueSet message = appServiceResponse.Message;
				if (message != null && ((IDictionary<string, object>)message).TryGetValue("Status", out object value) && value is string text)
				{
					if (text == "Success")
					{
						eventLogger.LogInformation($"AppInstallTracking: Successfully tracked install for '{productId}' (kind={kind})", 126u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\AppInstallTrackingClient.cs", "TrackInstallAsync");
						return;
					}
					string text2 = (((IDictionary<string, object>)message).TryGetValue("Error", out object value2) ? (value2 as string) : "unknown");
					eventLogger.LogWarning("AppInstallTracking: Service returned error for '" + productId + "': " + text2, 131u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\AppInstallTrackingClient.cs", "TrackInstallAsync");
				}
				else
				{
					eventLogger.LogWarning("AppInstallTracking: Response for '" + productId + "' was missing or had a malformed 'Status' field.", 136u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\AppInstallTrackingClient.cs", "TrackInstallAsync");
				}
			}
			catch (Exception exception_Details)
			{
				eventLogger.LogException("AppInstallTracking: Exception while tracking install", exception_Details, 142u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\AppInstallTrackingClient.cs", "TrackInstallAsync");
			}
		}
	}
	internal interface IInstaller
	{
		event EventHandler<InstallStatusUpdateEventArgs> InstallStatusUpdate;

		Task<bool> CheckForLicenseAsync(string productId);

		Task<bool> IsProductInstalled(string productId, string packageFamilyName);

		Task<bool> CheckForUpdatesAsync(string productId);

		Task<InstallStatus> ResumeExistingInstallAsync(string productId);

		Task<bool> GetProductEntitlementAsync(string productId, string campaignId);

		Task<InstallStatus> BeginInstallAsync(string productId, string packageFamilyName, string campaignId, string architecture);

		void CancelInstall(string productId);

		Task<InstallState> GetInstallStateAsync(string productId);
	}
	internal interface ILinkedEventLoggerAware
	{
		ILinkedEventLogger LinkedEventLogger { get; set; }
	}
	internal class InstallManager
	{
		public const string WindowsUpdateType = "WindowsUpdate";

		public const string WindowsUpdateAllUsersType = "WindowsUpdateAllUsers";

		public const string WindowsPackageManagerType = "WPM";

		public const string PackageRetrievalType = "PackageRetrieval";

		private static readonly Dictionary<string, IInstaller> _installers = new Dictionary<string, IInstaller>();

		private StoreEventLogger _eventLogger;

		private StoreAsimovLogger _asimovLogger;

		private ILinkedEventLogger _linkedEventLogger;

		private static readonly string WpmWinmdResourceName = "Microsoft.Management.Deployment.bin";

		private static readonly string WpmWinmdFileName = "Microsoft.Management.Deployment.winmd";

		private static readonly string StoreWinmdResourceName = "Microsoft.Services.Store.bin";

		private static readonly string StoreWinmdFileName = "Microsoft.Services.Store.winmd";

		public InstallManager(StoreEventLogger eventLogger, StoreAsimovLogger asimovLogger, ILinkedEventLogger linkedEventLogger)
		{
			_eventLogger = eventLogger;
			_asimovLogger = asimovLogger;
			_linkedEventLogger = linkedEventLogger;
		}

		public void SetLinkedEventLogger(ILinkedEventLogger linkedEventLogger)
		{
			_linkedEventLogger = linkedEventLogger;
			foreach (ILinkedEventLoggerAware item in _installers.Values.OfType<ILinkedEventLoggerAware>())
			{
				item.LinkedEventLogger = linkedEventLogger;
			}
		}

		public bool LoadWpmWinMd()
		{
			try
			{
				UnpackWinMd(WpmWinmdFileName, WpmWinmdResourceName);
				return true;
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Failed to pre-extract WPM winmd", exception_Details, 60u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\InstallManager.cs", "LoadWpmWinMd");
				return false;
			}
		}

		public IInstaller GetInstaller(string installerType)
		{
			if (!_installers.TryGetValue(installerType, out var value))
			{
				value = installerType switch
				{
					"WindowsUpdate" => new WuInstaller(_eventLogger, _asimovLogger, _linkedEventLogger), 
					"WindowsUpdateAllUsers" => new WuAllUsersInstaller(_eventLogger, _asimovLogger, _linkedEventLogger), 
					"WPM" => LoadWpmInstaller(), 
					"PackageRetrieval" => new PackageRetrievalInstaller(_eventLogger, _asimovLogger, _linkedEventLogger), 
					_ => null, 
				};
				if (value != null)
				{
					_installers[installerType] = value;
				}
			}
			return value;
		}

		private IInstaller LoadWpmInstaller()
		{
			try
			{
				return WpmInstaller.Create(_eventLogger, _asimovLogger);
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Unable to load WPM installer", exception_Details, 105u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\InstallManager.cs", "LoadWpmInstaller");
				return null;
			}
		}

		public bool LoadStoreWinMd()
		{
			try
			{
				UnpackWinMd(StoreWinmdFileName, StoreWinmdResourceName);
				return true;
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Unable to load Store winmd", exception_Details, 119u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\InstallManager.cs", "LoadStoreWinMd");
				return false;
			}
		}

		private string UnpackWinMd(string winmdFileName, string winmdResourceName)
		{
			return WinMdResourceExtractor.EnsureExtracted(winmdFileName, winmdResourceName);
		}

		private void CleanupWpmWinmd(string tempPath)
		{
			File.Delete(tempPath + "\\" + WpmWinmdFileName);
			Directory.Delete(tempPath);
		}
	}
	internal sealed class InstallProgressAggregator
	{
		private const string LogTag = "InstallProgressAggregator";

		private readonly StoreEventLogger _eventLogger;

		private readonly string _correlationId;

		private readonly Action<double> _onAggregate;

		private readonly object _gate = new object();

		private readonly long[] _weights;

		private readonly string[] _labels;

		private readonly double[] _percent;

		private readonly long _totalWeight;

		private double _lastForwarded = -1.0;

		public InstallProgressAggregator(IReadOnlyList<long> weights, Action<double> onAggregate, string correlationId, StoreEventLogger eventLogger, IReadOnlyList<string> labels = null)
		{
			_onAggregate = onAggregate;
			_correlationId = correlationId;
			_eventLogger = eventLogger;
			int num = weights?.Count ?? 0;
			_weights = new long[num];
			_percent = new double[num];
			_labels = new string[num];
			long num2 = 0L;
			for (int i = 0; i < num; i++)
			{
				long num3 = ((weights[i] > 0) ? weights[i] : 0);
				_weights[i] = num3;
				num2 += num3;
				_labels[i] = ((labels != null && i < labels.Count && !string.IsNullOrEmpty(labels[i])) ? labels[i] : $"#{i}");
			}
			if (num2 <= 0 && num > 0)
			{
				_eventLogger?.LogWarning("InstallProgressAggregator.ctor: " + _correlationId + " no package sizes available; falling back to uniform weighting.", 76u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\InstallProgressAggregator.cs", ".ctor");
				for (int j = 0; j < num; j++)
				{
					_weights[j] = 1L;
				}
				num2 = num;
			}
			_totalWeight = num2;
			_eventLogger?.LogInformation(string.Format("{0}.ctor: {1} packages={2}, totalBytes={3} (byte-weighted).", "InstallProgressAggregator", _correlationId, num, _totalWeight), 87u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\InstallProgressAggregator.cs", ".ctor");
		}

		public double Report(int packageIndex, double packagePercent)
		{
			return Update(packageIndex, packagePercent, "report");
		}

		public void Complete(int packageIndex)
		{
			Update(packageIndex, 100.0, "complete");
		}

		private double Update(int packageIndex, double packagePercent, string reason)
		{
			if (packageIndex < 0 || packageIndex >= _percent.Length || _totalWeight <= 0)
			{
				if (!(_lastForwarded < 0.0))
				{
					return _lastForwarded;
				}
				return 0.0;
			}
			double num;
			if (packagePercent < 0.0)
			{
				num = 0.0;
			}
			else
			{
				num = ((packagePercent > 100.0) ? 100.0 : packagePercent);
			}
			lock (_gate)
			{
				if (num > _percent[packageIndex])
				{
					_percent[packageIndex] = num;
				}
				double num2 = 0.0;
				for (int i = 0; i < _percent.Length; i++)
				{
					num2 += _percent[i] / 100.0 * (double)_weights[i];
				}
				double num3 = num2 / (double)_totalWeight * 100.0;
				if (num3 < _lastForwarded)
				{
					num3 = _lastForwarded;
				}
				_eventLogger?.LogVerbose(string.Format("{0}.{1}: {2} pkg[{3}] ({4})={5:F1}% -> overall={6:F1}%.", "InstallProgressAggregator", reason, _correlationId, packageIndex, _labels[packageIndex], _percent[packageIndex], num3), 140u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\InstallProgressAggregator.cs", "Update");
				if (num3 != _lastForwarded)
				{
					_lastForwarded = num3;
					_onAggregate?.Invoke(num3);
				}
				return num3;
			}
		}
	}
	public enum InstallState
	{
		AcquiringLicense = 2,
		Canceled = 7,
		Completed = 6,
		Downloading = 3,
		Error = 9,
		Installing = 5,
		Paused = 8,
		PausedLowBattery = 10,
		PausedWiFiRecommended = 11,
		PausedWiFiRequired = 12,
		Pending = 0,
		ReadyToDownload = 13,
		RestoringData = 4,
		Starting = 1,
		Unknown = -1,
		VerifyingPrerequisites = 1000,
		InstallingPrerequisites = 1001
	}
	public static class InstallStateHelper
	{
		public static InstallState AsPsiInstallState(this AppInstallState appInstallState)
		{
			try
			{
				return (InstallState)appInstallState;
			}
			catch
			{
				return InstallState.Unknown;
			}
		}
	}
	internal class InstallStatus
	{
		public string ProductId { get; set; }

		public InstallState InstallState { get; set; }

		public double PercentComplete { get; set; }

		public ulong BytesDownloaded { get; set; }

		public ulong DownloadSizeInBytes { get; set; }

		public Exception ErrorCode { get; set; }

		public InstallStatus(string productId, InstallState state)
		{
			ProductId = productId;
			InstallState = state;
		}

		public InstallStatus(AppInstallItem installItem)
		{
			ProductId = installItem.ProductId;
			AppInstallStatus currentStatus = installItem.GetCurrentStatus();
			InstallState = currentStatus.InstallState.AsPsiInstallState();
			PercentComplete = currentStatus.PercentComplete;
			BytesDownloaded = currentStatus.BytesDownloaded;
			DownloadSizeInBytes = currentStatus.DownloadSizeInBytes;
			ErrorCode = currentStatus.ErrorCode;
		}
	}
	internal class InstallStatusUpdateEventArgs : EventArgs
	{
		public InstallStatus Status { get; }

		public InstallStatusUpdateEventArgs(InstallStatus status)
		{
			Status = status;
		}
	}
	internal sealed class WpmInstaller : IInstaller
	{
		private readonly PackageManager _packageManager;

		private StoreEventLogger _eventLogger;

		private StoreAsimovLogger _asimovLogger;

		private InstallState _lastInstallState = InstallState.Unknown;

		private CatalogPackage _connectedPackage;

		private const string CorrelationVectorJsonFormat = "{{\"wingetId\":\"{0}\",\"info\":{{\"storeId\":\"{1}\",\"storeCv\":\"{2}\"}}}}";

		private static readonly Dictionary<int, InstallState> _stateMapping = new Dictionary<int, InstallState>
		{
			[WPMErrors.CancelledByUser] = InstallState.Canceled,
			[WPMErrors.ShellExecuteInstallFailed] = InstallState.Error,
			[-1978334965] = InstallState.Completed,
			[-1978334967] = InstallState.Completed,
			[-1978334966] = InstallState.Completed,
			[WPMErrors.AlreadyInstall] = InstallState.Completed,
			[WPMErrors.UpdateNotApplicable] = InstallState.Error,
			[WPMErrors.UpgradeVersionNotNewer] = InstallState.Error,
			[WPMErrors.UpgradeVersionUnknown] = InstallState.Error
		};

		public const byte Severity = 1;

		public const ushort Facility = 3333;

		private static readonly Guid CLSID_PackageManager = new Guid(3308932886u, 30846, 17060, 179, 4, 41, 239, 251, 75, 245, 151);

		private static readonly Guid CLSID_InstallOptions = new Guid(278261911u, 60310, 17723, 180, 230, 22, 19, 99, 127, 59, 20);

		private static readonly Guid CLSID_FindPackagesOptions = new Guid(1462627734u, 40032, 17702, 143, 146, 238, 125, 145, 211, 140, 26);

		private static readonly Guid CLSID_PackageMatchFilter = new Guid(3492584879u, 39388, 17052, 181, 3, 78, 80, 78, 74, 176, 0);

		private static readonly Guid CLSID_CreateCompositePackageCatalogOptions = new Guid(1382364344, 32326, 18376, 132, 22, 177, 104, 92, 50, 125, 55);

		private static readonly Guid IID_IPackageManager = new Guid(3010847673u, 62176, 23699, 135, 167, 182, 116, 151, 247, 229, 147);

		private static readonly Guid IID_IPackageManager2 = new Guid(2541972231u, 15474, 20606, 164, 109, 47, 154, 86, 225, 171, 10);

		private static readonly Guid IID_IInstallOptions = new Guid(1860819817u, 43848, 24178, 164, 116, 51, 169, 36, 205, 35, 179);

		private static readonly Guid IID_IFindPackagesOptions = new Guid(2770800349u, 32167, 22435, 186, 206, 242, 89, 53, 83, 86, 31);

		private static readonly Guid IID_IPackageMatchFilter = new Guid(3649170595u, 19941, 23255, 150, 122, 105, 140, 125, 96, 252, 59);

		private static readonly Guid IID_ICreateCompositePackageCatalogOptions = new Guid(564898422u, 2205, 20933, 167, 69, 200, 94, 239, 231, 1, 22);

		public static int CoCreateFailed { get; } = MakeHResult(1, 3333, 1);

		public static int CoCreateException { get; } = MakeHResult(1, 3333, 2);

		public static int StoreCatalogUnavailable { get; } = MakeHResult(1, 3333, 3);

		public static int PackageNotFoundInCatalog { get; } = MakeHResult(1, 3333, 4);

		public static int InstallFailedWithUnknownError { get; } = MakeHResult(1, 3333, 5);

		public static int CannotCancelInstall { get; } = MakeHResult(1, 3333, 6);

		public static int VersionTwoNotAvailable { get; } = MakeHResult(1, 3333, 7);

		public static int CannotInstallOrchestrator { get; } = MakeHResult(1, 3333, 16389);

		public event EventHandler<InstallStatusUpdateEventArgs> InstallStatusUpdate;

		private WpmInstaller(PackageManager packageManager, StoreEventLogger eventLogger, StoreAsimovLogger asimovLogger)
		{
			_packageManager = packageManager;
			_eventLogger = eventLogger;
			_asimovLogger = asimovLogger;
		}

		[MethodImpl(MethodImplOptions.NoInlining)]
		public static WpmInstaller Create(StoreEventLogger eventLogger, StoreAsimovLogger asimovLogger)
		{
			return new WpmInstaller(CreatePackageManager(), eventLogger, asimovLogger);
		}

		public Task<bool> CheckForLicenseAsync(string productId)
		{
			return Task.FromResult(result: true);
		}

		public async Task<bool> IsProductInstalled(string productId, string packageFamilyName)
		{
			if (!(await ConnectToPackageAsync(productId)))
			{
				return false;
			}
			CatalogPackage connectedPackage = _connectedPackage;
			return connectedPackage != null && connectedPackage.InstalledVersion != null;
		}

		public async Task<bool> CheckForUpdatesAsync(string productId)
		{
			if (!(await ConnectToPackageAsync(productId)))
			{
				return false;
			}
			if (_connectedPackage.InstalledVersion == null)
			{
				return true;
			}
			return (int)_connectedPackage.InstalledVersion.CompareToVersion(_connectedPackage.DefaultInstallVersion.Version) == 1;
		}

		public async Task<InstallStatus> ResumeExistingInstallAsync(string productId)
		{
			try
			{
				if (!(await ConnectToPackageAsync(productId)))
				{
					return null;
				}
				IAsyncOperationWithProgress<InstallResult, InstallProgress> installOperation = _packageManager.GetInstallProgress(_connectedPackage, (PackageCatalogInfo)null);
				if (installOperation != null)
				{
					Task.Run(() => WaitForInstallAsync(productId, installOperation));
					_lastInstallState = InstallState.Starting;
					return new InstallStatus(productId, _lastInstallState);
				}
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Error connecting to WPM install", exception_Details, 132u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WpmInstaller.cs", "ResumeExistingInstallAsync");
			}
			return null;
		}

		public Task<bool> GetProductEntitlementAsync(string productId, string campaignId)
		{
			return Task.FromResult(result: true);
		}

		public Task<InstallStatus> BeginInstallAsync(string productId, string packageFamilyName, string campaignId, string architecture)
		{
			_lastInstallState = InstallState.Starting;
			Task.Run(async () =>
			{
				_ = 1;
				try
				{
					if (!(await ConnectToPackageAsync(productId)))
					{
						OnInstallStatusChanged(productId, InstallState.Error, 0uL, 0uL, 0.0, Marshal.GetExceptionForHR(InstallFailedWithUnknownError));
					}
					else
					{
						InstallOptions val = CreateInstallOptions();
						val.put_PackageInstallScope((PackageInstallScope)0);
						val.put_PackageInstallMode((PackageInstallMode)1);
						val.put_CorrelationData($"{{\"wingetId\":\"{productId}\",\"info\":{{\"storeId\":\"{productId}\",\"storeCv\":\"{_asimovLogger.CorrelationVector.Base}\"}}}}");
						ApplyArchitecture(val, architecture);
						OnInstallStatusChanged(productId, InstallState.Starting, 0uL, 0uL);
						IAsyncOperationWithProgress<InstallResult, InstallProgress> asyncOperationWithProgress = ((_connectedPackage.InstalledVersion != null) ? _packageManager.UpgradePackageAsync(_connectedPackage, val) : _packageManager.InstallPackageAsync(_connectedPackage, val));
						if (asyncOperationWithProgress != null)
						{
							await WaitForInstallAsync(productId, asyncOperationWithProgress);
						}
						else
						{
							Marshal.ThrowExceptionForHR(InstallFailedWithUnknownError);
						}
					}
				}
				catch (Exception ex)
				{
					_eventLogger.LogException("Unable to start WPM install", ex, 186u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WpmInstaller.cs", "BeginInstallAsync");
					OnInstallStatusChanged(productId, InstallState.Error, 0uL, 0uL, 0.0, ex);
				}
			});
			return Task.FromResult(new InstallStatus(productId, _lastInstallState));
		}

		public void CancelInstall(string productId)
		{
			Task.Run(async () =>
			{
				try
				{
					OnInstallStatusChanged(productId, InstallState.Canceled, 0uL, 0uL);
					if (await ConnectToPackageAsync(productId))
					{
						_packageManager.GetInstallProgress(_connectedPackage, (PackageCatalogInfo)null)?.Cancel();
					}
				}
				catch (Exception exception_Details)
				{
					_eventLogger.LogException("Unable to cancel WPM install", exception_Details, 215u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WpmInstaller.cs", "CancelInstall");
				}
			});
		}

		public async Task<InstallState> GetInstallStateAsync(string productId)
		{
			try
			{
				if (!(await ConnectToPackageAsync(productId)))
				{
					return InstallState.Unknown;
				}
				if (_packageManager.GetInstallProgress(_connectedPackage, (PackageCatalogInfo)null) != null)
				{
					return _lastInstallState;
				}
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Error getting WPM install state", exception_Details, 239u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WpmInstaller.cs", "GetInstallStateAsync");
			}
			return InstallState.Unknown;
		}

		private void ApplyArchitecture(InstallOptions installOptions, string architecture)
		{
			if (!string.IsNullOrWhiteSpace(architecture))
			{
				if (!ArchitectureHelper.TryParse(architecture, out var architecture2))
				{
					_eventLogger.LogWarning("Unsupported WPM architecture '" + architecture + "'; using default package selection.", 259u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WpmInstaller.cs", "ApplyArchitecture");
					return;
				}
				Windows.System.ProcessorArchitecture processorArchitecture = architecture2.ToProcessorArchitecture();
				installOptions.AllowedArchitectures.Clear();
				installOptions.AllowedArchitectures.Add(processorArchitecture);
				_eventLogger.LogInformation($"WPM install architecture restricted to {processorArchitecture}.", 268u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WpmInstaller.cs", "ApplyArchitecture");
			}
		}

		private async Task<CatalogPackage> FindPackageInCatalogAsync(PackageCatalog catalog, string packageId)
		{
			try
			{
				FindPackagesOptions val = CreateFindPackagesOptions();
				PackageMatchFilter val2 = CreatePackageMatchFilter();
				val2.put_Field((PackageMatchField)1);
				val2.put_Option((PackageFieldMatchOption)0);
				val2.put_Value(packageId);
				val.Filters.Add(val2);
				FindPackagesResult val3 = await catalog.FindPackagesAsync(val);
				IReadOnlyList<MatchResult> readOnlyList = ((val3 != null) ? val3.Matches : null);
				if (readOnlyList != null && readOnlyList.Count > 0)
				{
					return readOnlyList[0].CatalogPackage;
				}
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Unknown package " + packageId, exception_Details, 299u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WpmInstaller.cs", "FindPackageInCatalogAsync");
			}
			return null;
		}

		private async Task<bool> ConnectToPackageAsync(string productId)
		{
			if (_connectedPackage != null)
			{
				return true;
			}
			PackageCatalogReference val2;
			try
			{
				CreateCompositePackageCatalogOptions val = CreateCreateCompositePackageCatalogOptions();
				val.Catalogs.Add(_packageManager.GetPredefinedPackageCatalog((PredefinedPackageCatalog)1));
				val2 = _packageManager.CreateCompositePackageCatalog(val);
			}
			catch (Exception ex)
			{
				_eventLogger.LogError(ex.Message, -1, 331u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WpmInstaller.cs", "ConnectToPackageAsync");
				return false;
			}
			if (val2 == null)
			{
				_eventLogger.LogError("The WPM store catalog is not available.", -1, 337u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WpmInstaller.cs", "ConnectToPackageAsync");
				return false;
			}
			ConnectResult val3 = await val2.ConnectAsync();
			if ((int)val3.Status == 0)
			{
				PackageCatalog packageCatalog = val3.PackageCatalog;
				if (packageCatalog != null)
				{
					CatalogPackage val4 = await FindPackageInCatalogAsync(packageCatalog, productId);
					if (val4 == null)
					{
						return false;
					}
					_connectedPackage = val4;
					return true;
				}
			}
			return false;
		}

		private async Task WaitForInstallAsync(string productId, IAsyncOperationWithProgress<InstallResult, InstallProgress> installOperation)
		{
			Architecture oSArchitecture = NativeArchitecture.OSArchitecture;
			if ((uint)(oSArchitecture - 2) <= 1u)
			{
				OnInstallStatusChanged(productId, InstallState.Installing, 0uL, 0uL);
			}
			else
			{
				installOperation.Progress = (IAsyncOperationWithProgress<InstallResult, InstallProgress> operation, InstallProgress progress) =>
				{
					//IL_0000: Unknown result type (might be due to invalid IL or missing references)
					//IL_0001: Unknown result type (might be due to invalid IL or missing references)
					//IL_0006: Unknown result type (might be due to invalid IL or missing references)
					//IL_0007: Unknown result type (might be due to invalid IL or missing references)
					//IL_0009: Invalid comparison between Unknown and I4
					//IL_001d: Unknown result type (might be due to invalid IL or missing references)
					//IL_0023: Unknown result type (might be due to invalid IL or missing references)
					//IL_0029: Unknown result type (might be due to invalid IL or missing references)
					//IL_000b: Unknown result type (might be due to invalid IL or missing references)
					//IL_000d: Invalid comparison between Unknown and I4
					//IL_004d: Unknown result type (might be due to invalid IL or missing references)
					//IL_0053: Unknown result type (might be due to invalid IL or missing references)
					//IL_0059: Unknown result type (might be due to invalid IL or missing references)
					PackageInstallProgressState state = progress.State;
					if ((int)state != 1)
					{
						if ((int)state == 2)
						{
							OnInstallStatusChanged(productId, InstallState.Installing, progress.BytesRequired, progress.BytesDownloaded, progress.InstallationProgress * 100.0);
						}
					}
					else
					{
						OnInstallStatusChanged(productId, InstallState.Downloading, progress.BytesRequired, progress.BytesDownloaded, progress.DownloadProgress * 100.0);
					}
				};
			}
			try
			{
				InstallResult val = await installOperation;
				if (val == null)
				{
					OnInstallStatusChanged(productId, InstallState.Canceled, 0uL, 0uL);
					return;
				}
				Exception ex = val.ExtendedErrorCode;
				bool flag = (int)val.Status > 0;
				if (flag)
				{
					bool flag2 = ((ex == null || ex.HResult == 0) ? true : false);
					flag = flag2;
				}
				if (flag)
				{
					ex = Marshal.GetExceptionForHR(InstallFailedWithUnknownError);
				}
				else if (ex != null && ex.HResult == -2147023673)
				{
					ex = Marshal.GetExceptionForHR(WPMErrors.CancelledByUser);
				}
				else if (ex != null && ex.HResult == WPMErrors.ShellExecuteInstallFailed)
				{
					ex = new ShellExecuteException(val.InstallerErrorCode);
				}
				flag = ((ex == null || ex.HResult == 0) ? true : false);
				bool flag3 = flag;
				OnInstallStatusChanged(productId, flag3 ? InstallState.Completed : InstallState.Error, 0uL, 0uL, 0.0, ex);
			}
			catch (Exception ex2) when (ex2.HResult == -2147023673)
			{
				OnInstallStatusChanged(productId, InstallState.Canceled, 0uL, 0uL, 0.0, ex2);
			}
		}

		private void OnInstallStatusChanged(string productId, InstallState newInstallState, ulong downloadSize = 0uL, ulong downloadedBytes = 0uL, double progress = 0.0, Exception error = null)
		{
			if (error != null && _stateMapping.TryGetValue(error.HResult, out var value))
			{
				newInstallState = value;
			}
			_lastInstallState = newInstallState;
			InstallStatus status = new InstallStatus(productId, newInstallState)
			{
				PercentComplete = progress,
				BytesDownloaded = downloadedBytes,
				DownloadSizeInBytes = downloadSize,
				ErrorCode = error
			};
			InstallStatusUpdate?.Invoke(this, new InstallStatusUpdateEventArgs(status));
		}

		private static int MakeHResult(byte severity, ushort facility, ushort value)
		{
			return (severity << 31) | (facility << 16) | value;
		}

		[DllImport("ole32", EntryPoint = "CoCreateInstance", ExactSpelling = true)]
		private unsafe static extern uint CoCreatePackageManagerInstance(Guid* rclsid, void* pUnkOuter, uint dwClsContext, Guid* riid, out PackageManager ppv);

		[DllImport("ole32", EntryPoint = "CoCreateInstance", ExactSpelling = true)]
		private unsafe static extern uint CoCreateInstallOptionsInstance(Guid* rclsid, void* pUnkOuter, uint dwClsContext, Guid* riid, out InstallOptions ppv);

		[DllImport("ole32", EntryPoint = "CoCreateInstance", ExactSpelling = true)]
		private unsafe static extern uint CoCreateFindPackagesOptionsInstance(Guid* rclsid, void* pUnkOuter, uint dwClsContext, Guid* riid, out FindPackagesOptions ppv);

		[DllImport("ole32", EntryPoint = "CoCreateInstance", ExactSpelling = true)]
		private unsafe static extern uint CoCreatePackageMatchFilterInstance(Guid* rclsid, void* pUnkOuter, uint dwClsContext, Guid* riid, out PackageMatchFilter ppv);

		[DllImport("ole32", EntryPoint = "CoCreateInstance", ExactSpelling = true)]
		private unsafe static extern uint CoCreateCreateCompositePackageCatalogOptionsInstance(Guid* rclsid, void* pUnkOuter, uint dwClsContext, Guid* riid, out CreateCompositePackageCatalogOptions ppv);

		internal unsafe static PackageManager CreatePackageManager()
		{
			return ComMarshaller.CreateInstanceFromLocalServer<PackageManager>(CLSID_PackageManager, IID_IPackageManager, CoCreatePackageManagerInstance);
		}

		private unsafe static InstallOptions CreateInstallOptions()
		{
			return ComMarshaller.CreateInstanceFromLocalServer<InstallOptions>(CLSID_InstallOptions, IID_IInstallOptions, CoCreateInstallOptionsInstance);
		}

		internal unsafe static FindPackagesOptions CreateFindPackagesOptions()
		{
			return ComMarshaller.CreateInstanceFromLocalServer<FindPackagesOptions>(CLSID_FindPackagesOptions, IID_IFindPackagesOptions, CoCreateFindPackagesOptionsInstance);
		}

		internal unsafe static PackageMatchFilter CreatePackageMatchFilter()
		{
			return ComMarshaller.CreateInstanceFromLocalServer<PackageMatchFilter>(CLSID_PackageMatchFilter, IID_IPackageMatchFilter, CoCreatePackageMatchFilterInstance);
		}

		internal unsafe static CreateCompositePackageCatalogOptions CreateCreateCompositePackageCatalogOptions()
		{
			return ComMarshaller.CreateInstanceFromLocalServer<CreateCompositePackageCatalogOptions>(CLSID_CreateCompositePackageCatalogOptions, IID_ICreateCompositePackageCatalogOptions, CoCreateCreateCompositePackageCatalogOptionsInstance);
		}
	}
	internal class WuAllUsersInstaller(StoreEventLogger eventLogger, StoreAsimovLogger asimovLogger, ILinkedEventLogger linkedEventLogger) : WuInstaller(eventLogger, asimovLogger, linkedEventLogger)
	{
		[CompilerGenerated]
		private sealed class <>c__DisplayClass6_0
		{
			public string productId;

			public Func<AppInstallItem, bool> <>9__0;

			internal bool <CheckForUpdatesAsync>b__0(AppInstallItem i)
			{
				return i?.ProductId == productId;
			}
		}

		[StructLayout(LayoutKind.Auto)]
		[CompilerGenerated]
		private struct <CheckForUpdatesAsync>d__6 : IAsyncStateMachine
		{
			public int <>1__state;

			public AsyncTaskMethodBuilder<bool> <>t__builder;

			public string productId;

			public WuAllUsersInstaller <>4__this;

			private <>c__DisplayClass6_0 <>8__1;

			private bool <hasUpdate>5__2;

			private TaskAwaiter<AppInstallItem> <>u__1;

			private int <waited>5__3;

			private TaskAwaiter <>u__2;

			private void MoveNext()
			{
				// ILSpy could not decompile this member: Error decompiling @0600081B StoreInstaller.Acquisition.WuAllUsersInstaller.<CheckForUpdatesAsync>d__6.MoveNext: Value cannot be null. (Parameter 'source')
				// Please report the exception below,
				// along with the assembly it came from, at https://github.com/icsharpcode/ILSpy/issues/new
				// Error decompiling @0600081B StoreInstaller.Acquisition.WuAllUsersInstaller.<CheckForUpdatesAsync>d__6.MoveNext
				// in assembly "D:/CCC ONE Lobby Installer.exe"
				//  ---> System.ArgumentNullException: Value cannot be null. (Parameter 'source')
				//    at System.Linq.ThrowHelper.ThrowArgumentNullException(ExceptionArgument) + 0x31
				//    at System.Linq.Enumerable.Take[TSource](IEnumerable`1, Int32) + 0x48
				//    at ICSharpCode.Decompiler.CSharp.ArgumentList.GetArgumentResolveResultsDirect(Int32) + 0x24
				//    at ICSharpCode.Decompiler.CSharp.Disambiguator.Probe() + 0xc8
				//    at ICSharpCode.Decompiler.CSharp.Disambiguator.Run() + 0x10
				//    at ICSharpCode.Decompiler.CSharp.Disambiguator.ForMethodReference(ExpressionBuilder, IMethod, IType, TranslatedExpression, Boolean, ExpectedTargetDetails, Boolean, Boolean) + 0x103
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.DisambiguateDelegateReference(IMethod, IMethod, ExpectedTargetDetails, ILInstruction) + 0x25f
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.BuildDelegateReference(IMethod, IMethod, ExpectedTargetDetails, ILInstruction) + 0x53
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.HandleDelegateConstruction(IType, IMethod, ExpectedTargetDetails, ILInstruction, ILInstruction) + 0x5f
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(LdVirtDelegate) + 0x3d
				//    at ICSharpCode.Decompiler.IL.LdVirtDelegate.AcceptVisitor[C,T](ILVisitor`2, C) + 0x48
				//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.Translate(ILInstruction, IType) + 0xa7
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.BuildArgumentList(ExpectedTargetDetails, ResolveResult, IMethod, Int32, IReadOnlyList`1, IReadOnlyList`1, Boolean) + 0x38f
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(OpCode, IMethod, IReadOnlyList`1, IReadOnlyList`1, IType) + 0x4e7
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(CallInstruction, IType) + 0x12f
				//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.VisitCall(Call, TranslationContext) + 0x57
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Default(ILInstruction) + 0xa7
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlock(Block) + 0x51
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitIfInstruction(IfInstruction) + 0x3d
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockStatement, BlockContainer, IEnumerable`1, Boolean) + 0x26b
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockContainer, Boolean) + 0x47
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlockContainer(BlockContainer) + 0x94
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertAsBlock(ILInstruction) + 0x11
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitTryFinally(TryFinally) + 0x28
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlock(Block) + 0x51
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertSwitchSectionBody(SwitchSection, ILInstruction) + 0x15
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.TranslateSwitch(BlockContainer, SwitchInstruction) + 0x656
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlockContainer(BlockContainer) + 0x66
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockStatement, BlockContainer, IEnumerable`1, Boolean) + 0x26b
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockContainer, Boolean) + 0x47
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlockContainer(BlockContainer) + 0x94
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertAsBlock(ILInstruction) + 0x11
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitTryCatch(TryCatch) + 0x45
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockStatement, BlockContainer, IEnumerable`1, Boolean) + 0x26b
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockContainer, Boolean) + 0x47
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlockContainer(BlockContainer) + 0x94
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertAsBlock(ILInstruction) + 0x11
				//    at ICSharpCode.Decompiler.CSharp.CSharpDecompiler.DecompileBody(IMethod, EntityDeclaration, DecompileRun, ITypeResolveContext, ExtensionInfo) + 0x426
				// -- continuing with outer exception (ICSharpCode.Decompiler.DecompilerException) --
				// 
			}

			void IAsyncStateMachine.MoveNext()
			{
				//ILSpy generated this explicit interface implementation from .override directive in MoveNext
				this.MoveNext();
			}

			[DebuggerHidden]
			private void SetStateMachine(IAsyncStateMachine stateMachine)
			{
				<>t__builder.SetStateMachine(stateMachine);
			}

			void IAsyncStateMachine.SetStateMachine(IAsyncStateMachine stateMachine)
			{
				//ILSpy generated this explicit interface implementation from .override directive in SetStateMachine
				this.SetStateMachine(stateMachine);
			}
		}

		[StructLayout(LayoutKind.Auto)]
		[CompilerGenerated]
		private struct <OnItemStatusChanged>d__10 : IAsyncStateMachine
		{
			public int <>1__state;

			public AsyncVoidMethodBuilder <>t__builder;

			public AppInstallManagerItemEventArgs args;

			public WuAllUsersInstaller <>4__this;

			public AppInstallManager sender;

			private AppInstallItem <item>5__2;

			private TaskAwaiter<DeploymentResult> <>u__1;

			private void MoveNext()
			{
				// ILSpy could not decompile this member: Error decompiling @0600081F StoreInstaller.Acquisition.WuAllUsersInstaller.<OnItemStatusChanged>d__10.MoveNext: Value cannot be null. (Parameter 'source')
				// Please report the exception below,
				// along with the assembly it came from, at https://github.com/icsharpcode/ILSpy/issues/new
				// Error decompiling @0600081F StoreInstaller.Acquisition.WuAllUsersInstaller.<OnItemStatusChanged>d__10.MoveNext
				// in assembly "D:/CCC ONE Lobby Installer.exe"
				//  ---> System.ArgumentNullException: Value cannot be null. (Parameter 'source')
				//    at System.Linq.ThrowHelper.ThrowArgumentNullException(ExceptionArgument) + 0x31
				//    at System.Linq.Enumerable.Take[TSource](IEnumerable`1, Int32) + 0x48
				//    at ICSharpCode.Decompiler.CSharp.ArgumentList.GetArgumentResolveResultsDirect(Int32) + 0x24
				//    at ICSharpCode.Decompiler.CSharp.Disambiguator.Probe() + 0xc8
				//    at ICSharpCode.Decompiler.CSharp.Disambiguator.Run() + 0x10
				//    at ICSharpCode.Decompiler.CSharp.Disambiguator.ForMethodReference(ExpressionBuilder, IMethod, IType, TranslatedExpression, Boolean, ExpectedTargetDetails, Boolean, Boolean) + 0x103
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.DisambiguateDelegateReference(IMethod, IMethod, ExpectedTargetDetails, ILInstruction) + 0x25f
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.BuildDelegateReference(IMethod, IMethod, ExpectedTargetDetails, ILInstruction) + 0x53
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.HandleDelegateConstruction(IType, IMethod, ExpectedTargetDetails, ILInstruction, ILInstruction) + 0x5f
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(LdVirtDelegate) + 0x3d
				//    at ICSharpCode.Decompiler.IL.LdVirtDelegate.AcceptVisitor[C,T](ILVisitor`2, C) + 0x48
				//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.Translate(ILInstruction, IType) + 0xa7
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.BuildArgumentList(ExpectedTargetDetails, ResolveResult, IMethod, Int32, IReadOnlyList`1, IReadOnlyList`1, Boolean) + 0x38f
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(OpCode, IMethod, IReadOnlyList`1, IReadOnlyList`1, IType) + 0x4e7
				//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(CallInstruction, IType) + 0x12f
				//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.VisitCall(Call, TranslationContext) + 0x57
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Default(ILInstruction) + 0xa7
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlock(Block) + 0x51
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitIfInstruction(IfInstruction) + 0x56
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlock(Block) + 0x51
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitIfInstruction(IfInstruction) + 0x56
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockStatement, BlockContainer, IEnumerable`1, Boolean) + 0x26b
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockContainer, Boolean) + 0x47
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlockContainer(BlockContainer) + 0x94
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertAsBlock(ILInstruction) + 0x11
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitTryCatch(TryCatch) + 0x45
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockStatement, BlockContainer, IEnumerable`1, Boolean) + 0x26b
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockContainer, Boolean) + 0x47
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlockContainer(BlockContainer) + 0x94
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertAsBlock(ILInstruction) + 0x11
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitTryCatch(TryCatch) + 0x45
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockStatement, BlockContainer, IEnumerable`1, Boolean) + 0x26b
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockContainer, Boolean) + 0x47
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlockContainer(BlockContainer) + 0x94
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
				//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertAsBlock(ILInstruction) + 0x11
				//    at ICSharpCode.Decompiler.CSharp.CSharpDecompiler.DecompileBody(IMethod, EntityDeclaration, DecompileRun, ITypeResolveContext, ExtensionInfo) + 0x426
				// -- continuing with outer exception (ICSharpCode.Decompiler.DecompilerException) --
				// 
			}

			void IAsyncStateMachine.MoveNext()
			{
				//ILSpy generated this explicit interface implementation from .override directive in MoveNext
				this.MoveNext();
			}

			[DebuggerHidden]
			private void SetStateMachine(IAsyncStateMachine stateMachine)
			{
				<>t__builder.SetStateMachine(stateMachine);
			}

			void IAsyncStateMachine.SetStateMachine(IAsyncStateMachine stateMachine)
			{
				//ILSpy generated this explicit interface implementation from .override directive in SetStateMachine
				this.SetStateMachine(stateMachine);
			}
		}

		private string _packageFamilyName;

		private string _storeAgentClientAppId;

		private bool _isUpdate;

		private readonly Stopwatch _installStopwatch = new Stopwatch();

		public override Task<bool> IsProductInstalled(string productId, string packageFamilyName)
		{
			_packageFamilyName = packageFamilyName;
			return base.IsProductInstalled(productId, packageFamilyName);
		}

		[AsyncStateMachine(typeof(<CheckForUpdatesAsync>d__6))]
		public override Task<bool> CheckForUpdatesAsync(string productId)
		{
			// ILSpy could not decompile this member: Error decompiling @060005C4 StoreInstaller.Acquisition.WuAllUsersInstaller.CheckForUpdatesAsync: Value cannot be null. (Parameter 'source')
			// Please report the exception below,
			// along with the assembly it came from, at https://github.com/icsharpcode/ILSpy/issues/new
			// Error decompiling @060005C4 StoreInstaller.Acquisition.WuAllUsersInstaller.CheckForUpdatesAsync
			// in assembly "D:/CCC ONE Lobby Installer.exe"
			//  ---> System.ArgumentNullException: Value cannot be null. (Parameter 'source')
			//    at System.Linq.ThrowHelper.ThrowArgumentNullException(ExceptionArgument) + 0x31
			//    at System.Linq.Enumerable.Take[TSource](IEnumerable`1, Int32) + 0x48
			//    at ICSharpCode.Decompiler.CSharp.ArgumentList.GetArgumentResolveResultsDirect(Int32) + 0x24
			//    at ICSharpCode.Decompiler.CSharp.Disambiguator.Probe() + 0xc8
			//    at ICSharpCode.Decompiler.CSharp.Disambiguator.Run() + 0x10
			//    at ICSharpCode.Decompiler.CSharp.Disambiguator.ForMethodReference(ExpressionBuilder, IMethod, IType, TranslatedExpression, Boolean, ExpectedTargetDetails, Boolean, Boolean) + 0x103
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.DisambiguateDelegateReference(IMethod, IMethod, ExpectedTargetDetails, ILInstruction) + 0x25f
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.BuildDelegateReference(IMethod, IMethod, ExpectedTargetDetails, ILInstruction) + 0x53
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.HandleDelegateConstruction(IType, IMethod, ExpectedTargetDetails, ILInstruction, ILInstruction) + 0x5f
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(LdVirtDelegate) + 0x3d
			//    at ICSharpCode.Decompiler.IL.LdVirtDelegate.AcceptVisitor[C,T](ILVisitor`2, C) + 0x48
			//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.Translate(ILInstruction, IType) + 0xa7
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.BuildArgumentList(ExpectedTargetDetails, ResolveResult, IMethod, Int32, IReadOnlyList`1, IReadOnlyList`1, Boolean) + 0x38f
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(OpCode, IMethod, IReadOnlyList`1, IReadOnlyList`1, IType) + 0x4e7
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(CallInstruction, IType) + 0x12f
			//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.VisitCall(Call, TranslationContext) + 0x57
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Default(ILInstruction) + 0xa7
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlock(Block) + 0x51
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitIfInstruction(IfInstruction) + 0x3d
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockStatement, BlockContainer, IEnumerable`1, Boolean) + 0x26b
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockContainer, Boolean) + 0x47
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlockContainer(BlockContainer) + 0x94
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertAsBlock(ILInstruction) + 0x11
			//    at ICSharpCode.Decompiler.CSharp.CSharpDecompiler.DecompileBody(IMethod, EntityDeclaration, DecompileRun, ITypeResolveContext, ExtensionInfo) + 0x426
			// -- continuing with outer exception (ICSharpCode.Decompiler.DecompilerException) --
			// 
		}

		public override async Task<InstallStatus> BeginInstallAsync(string productId, string packageFamilyName, string campaignId, string architecture)
		{
			_packageFamilyName = packageFamilyName;
			try
			{
				if (ApiInformation.IsMethodPresent(typeof(AppInstallManager).FullName, "StartProductInstallAsync", 5u))
				{
					AppInstallOptions installOptions = new AppInstallOptions
					{
						InstallForAllUsers = true,
						StageButDoNotInstall = true,
						LaunchAfterInstall = false,
						AllowForcedAppRestart = false
					};
					IReadOnlyList<AppInstallItem> readOnlyList = await AppInstallManager.StartProductInstallAsync(productId, string.Empty, App.StoreInstallerClientId, _asimovLogger.CorrelationVector.Increment(), installOptions);
					if (readOnlyList == null || !readOnlyList.Any())
					{
						return null;
					}
					AppInstallItem installItem = readOnlyList.First();
					try
					{
						AppInstallManager.MoveToFrontOfDownloadQueue(productId, _asimovLogger.CorrelationVector.Increment());
					}
					catch (Exception ex) when (ex.HResult == -2147483637)
					{
						FireProductEvent(productId, InstallState.Completed);
						return null;
					}
					return new InstallStatus(installItem);
				}
				_eventLogger.LogInformation("StartProductInstallAsync API is not present. All-users install is not supported in this environment.", 144u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WuAllUsersInstaller.cs", "BeginInstallAsync");
				return null;
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Exception while calling StartProductInstallAsync", exception_Details, 165u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WuAllUsersInstaller.cs", "BeginInstallAsync");
				return null;
			}
		}

		public override async Task<bool> GetProductEntitlementAsync(string productId, string campaignId)
		{
			if (ApiInformation.IsMethodPresent(typeof(AppInstallManager).FullName, "GetFreeDeviceEntitlementAsync", 3u))
			{
				LinkedEventLogger.Write(new LinkedEventData.PurchaseStartedV4
				{
					type = PurchaseType.Free,
					skuId = string.Empty,
					availabilityId = string.Empty,
					price = 0.0,
					provider = PurchaseExperienceProvider.Unknown
				}, LinkedEventContextFactory.GetProductAndPageAndContentContext);
				string exceptionMessage = string.Empty;
				GetEntitlementResult getEntitlementResult;
				try
				{
					getEntitlementResult = await AppInstallManager.GetFreeDeviceEntitlementAsync(productId, campaignId, _asimovLogger.CorrelationVector.Increment());
				}
				catch (Exception ex)
				{
					_eventLogger.LogException("Exception while getting device entitlement", ex, 197u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WuAllUsersInstaller.cs", "GetProductEntitlementAsync");
					exceptionMessage = ex.Message;
					getEntitlementResult = null;
				}
				if (getEntitlementResult == null || getEntitlementResult.Status != GetEntitlementStatus.Succeeded)
				{
					LinkedEventLogger.Write(new LinkedEventData.PurchaseFailedV3
					{
						err = ErrorInfo.FromMessage(getEntitlementResult?.Status.ToString() ?? exceptionMessage),
						result = CompletionType.Failed,
						orderId = string.Empty
					}, LinkedEventContextFactory.GetProductAndPageAndContentAndPurchaseContext);
					return false;
				}
				_asimovLogger.PurchaseBegin();
				LinkedEventLogger.Write(new LinkedEventData.PurchaseCompletedV3
				{
					result = CompletionType.Succeeded,
					orderId = string.Empty,
					paymentFamily = string.Empty,
					paymentType = string.Empty,
					rewardsUsed = false,
					giftCardUsed = false,
					provider = PurchaseExperienceProvider.Unknown
				}, LinkedEventContextFactory.GetProductAndPageAndContentAndPurchaseContext);
				_asimovLogger.PurchaseOrderFulfillment("Success", getEntitlementResult.Status.ToString());
				return true;
			}
			return false;
		}

		public override Task<InstallStatus> ResumeExistingInstallAsync(string productId)
		{
			foreach (AppInstallItem appInstallItem in AppInstallManager.AppInstallItems)
			{
				if (appInstallItem?.ProductId == productId)
				{
					_eventLogger.LogInformation("AllUsers: Existing install found for " + productId + "; cannot proceed with all-users provisioning", 253u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WuAllUsersInstaller.cs", "ResumeExistingInstallAsync");
					return Task.FromResult(new InstallStatus(appInstallItem));
				}
			}
			return Task.FromResult<InstallStatus>(null);
		}

		[AsyncStateMachine(typeof(<OnItemStatusChanged>d__10))]
		protected override void OnItemStatusChanged(AppInstallManager sender, AppInstallManagerItemEventArgs args)
		{
			// ILSpy could not decompile this member: Error decompiling @060005C8 StoreInstaller.Acquisition.WuAllUsersInstaller.OnItemStatusChanged: Value cannot be null. (Parameter 'source')
			// Please report the exception below,
			// along with the assembly it came from, at https://github.com/icsharpcode/ILSpy/issues/new
			// Error decompiling @060005C8 StoreInstaller.Acquisition.WuAllUsersInstaller.OnItemStatusChanged
			// in assembly "D:/CCC ONE Lobby Installer.exe"
			//  ---> System.ArgumentNullException: Value cannot be null. (Parameter 'source')
			//    at System.Linq.ThrowHelper.ThrowArgumentNullException(ExceptionArgument) + 0x31
			//    at System.Linq.Enumerable.Take[TSource](IEnumerable`1, Int32) + 0x48
			//    at ICSharpCode.Decompiler.CSharp.ArgumentList.GetArgumentResolveResultsDirect(Int32) + 0x24
			//    at ICSharpCode.Decompiler.CSharp.Disambiguator.Probe() + 0xc8
			//    at ICSharpCode.Decompiler.CSharp.Disambiguator.Run() + 0x10
			//    at ICSharpCode.Decompiler.CSharp.Disambiguator.ForMethodReference(ExpressionBuilder, IMethod, IType, TranslatedExpression, Boolean, ExpectedTargetDetails, Boolean, Boolean) + 0x103
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.DisambiguateDelegateReference(IMethod, IMethod, ExpectedTargetDetails, ILInstruction) + 0x25f
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.BuildDelegateReference(IMethod, IMethod, ExpectedTargetDetails, ILInstruction) + 0x53
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.HandleDelegateConstruction(IType, IMethod, ExpectedTargetDetails, ILInstruction, ILInstruction) + 0x5f
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(LdVirtDelegate) + 0x3d
			//    at ICSharpCode.Decompiler.IL.LdVirtDelegate.AcceptVisitor[C,T](ILVisitor`2, C) + 0x48
			//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.Translate(ILInstruction, IType) + 0xa7
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.BuildArgumentList(ExpectedTargetDetails, ResolveResult, IMethod, Int32, IReadOnlyList`1, IReadOnlyList`1, Boolean) + 0x38f
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(OpCode, IMethod, IReadOnlyList`1, IReadOnlyList`1, IType) + 0x4e7
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(CallInstruction, IType) + 0x12f
			//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.VisitCall(Call, TranslationContext) + 0x57
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Default(ILInstruction) + 0xa7
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockStatement, BlockContainer, IEnumerable`1, Boolean) + 0x26b
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockContainer, Boolean) + 0x47
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlockContainer(BlockContainer) + 0x94
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertAsBlock(ILInstruction) + 0x11
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitTryCatch(TryCatch) + 0x45
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlock(Block) + 0x51
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitIfInstruction(IfInstruction) + 0x3d
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlock(Block) + 0x51
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitIfInstruction(IfInstruction) + 0x3d
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockStatement, BlockContainer, IEnumerable`1, Boolean) + 0x26b
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockContainer, Boolean) + 0x47
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlockContainer(BlockContainer) + 0x94
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertAsBlock(ILInstruction) + 0x11
			//    at ICSharpCode.Decompiler.CSharp.CSharpDecompiler.DecompileBody(IMethod, EntityDeclaration, DecompileRun, ITypeResolveContext, ExtensionInfo) + 0x426
			// -- continuing with outer exception (ICSharpCode.Decompiler.DecompilerException) --
			// 
		}

		private void CancelInstallItem(string productId)
		{
			try
			{
				AppInstallManager.Cancel(productId);
			}
			catch (Exception ex) when (ex.HResult == -2147483637)
			{
			}
		}

		private void FailAndCancelInstall(string productId, int hResult = -2147467259)
		{
			EmitEndInstall(productId, hResult);
			CancelInstallItem(productId);
			FireProductEvent(productId, InstallState.Error);
		}

		private void EmitEndInstall(string productId, int hResult)
		{
			_installStopwatch.Stop();
			StoreAgentEventSource.Instance.EndInstall(productId, _packageFamilyName ?? string.Empty, _storeAgentClientAppId, _asimovLogger.CorrelationVector.Increment(), hResult, (ulong)_installStopwatch.ElapsedMilliseconds, _isUpdate);
		}
	}
	internal class WuInstaller : IInstaller, ILinkedEventLoggerAware
	{
		protected const int E_BOUNDS = -2147483637;

		protected StoreEventLogger _eventLogger;

		protected StoreAsimovLogger _asimovLogger;

		private Lazy<AppInstallManager> _appInstallManager;

		protected AppInstallManager AppInstallManager => _appInstallManager.Value;

		public ILinkedEventLogger LinkedEventLogger { get; set; }

		public event EventHandler<InstallStatusUpdateEventArgs> InstallStatusUpdate;

		public WuInstaller(StoreEventLogger eventLogger, StoreAsimovLogger asimovLogger, ILinkedEventLogger linkedEventLogger)
		{
			// ILSpy could not decompile this member: Error decompiling @060005D0 StoreInstaller.Acquisition.WuInstaller..ctor: Value cannot be null. (Parameter 'source')
			// Please report the exception below,
			// along with the assembly it came from, at https://github.com/icsharpcode/ILSpy/issues/new
			// Error decompiling @060005D0 StoreInstaller.Acquisition.WuInstaller..ctor
			// in assembly "D:/CCC ONE Lobby Installer.exe"
			//  ---> System.ArgumentNullException: Value cannot be null. (Parameter 'source')
			//    at System.Linq.ThrowHelper.ThrowArgumentNullException(ExceptionArgument) + 0x31
			//    at System.Linq.Enumerable.Take[TSource](IEnumerable`1, Int32) + 0x48
			//    at ICSharpCode.Decompiler.CSharp.ArgumentList.GetArgumentResolveResultsDirect(Int32) + 0x24
			//    at ICSharpCode.Decompiler.CSharp.Disambiguator.Probe() + 0xc8
			//    at ICSharpCode.Decompiler.CSharp.Disambiguator.Run() + 0x10
			//    at ICSharpCode.Decompiler.CSharp.Disambiguator.ForMethodReference(ExpressionBuilder, IMethod, IType, TranslatedExpression, Boolean, ExpectedTargetDetails, Boolean, Boolean) + 0x103
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.DisambiguateDelegateReference(IMethod, IMethod, ExpectedTargetDetails, ILInstruction) + 0x25f
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.BuildDelegateReference(IMethod, IMethod, ExpectedTargetDetails, ILInstruction) + 0x53
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.HandleDelegateConstruction(IType, IMethod, ExpectedTargetDetails, ILInstruction, ILInstruction) + 0x5f
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(LdVirtDelegate) + 0x3d
			//    at ICSharpCode.Decompiler.IL.LdVirtDelegate.AcceptVisitor[C,T](ILVisitor`2, C) + 0x48
			//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.Translate(ILInstruction, IType) + 0xa7
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.BuildArgumentList(ExpectedTargetDetails, ResolveResult, IMethod, Int32, IReadOnlyList`1, IReadOnlyList`1, Boolean) + 0x38f
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(OpCode, IMethod, IReadOnlyList`1, IReadOnlyList`1, IType) + 0x4e7
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(CallInstruction, IType) + 0x12f
			//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.VisitCall(Call, TranslationContext) + 0x57
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Default(ILInstruction) + 0xa7
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockStatement, BlockContainer, IEnumerable`1, Boolean) + 0x26b
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockContainer, Boolean) + 0x47
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlockContainer(BlockContainer) + 0x94
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertAsBlock(ILInstruction) + 0x11
			//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.TranslateFunction(IType, ILFunction) + 0x135
			//    at ICSharpCode.Decompiler.IL.ILFunction.AcceptVisitor[C,T](ILVisitor`2, C) + 0x32
			//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.Translate(ILInstruction, IType) + 0xa7
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.BuildArgumentList(ExpectedTargetDetails, ResolveResult, IMethod, Int32, IReadOnlyList`1, IReadOnlyList`1, Boolean) + 0x38f
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(OpCode, IMethod, IReadOnlyList`1, IReadOnlyList`1, IType) + 0x4e7
			//    at ICSharpCode.Decompiler.CSharp.CallBuilder.Build(CallInstruction, IType) + 0x12f
			//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.VisitNewObj(NewObj, TranslationContext) + 0x150
			//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.Translate(ILInstruction, IType) + 0xa7
			//    at ICSharpCode.Decompiler.CSharp.ExpressionBuilder.VisitStObj(StObj, TranslationContext) + 0x311
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitStObj(StObj) + 0xa9
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockStatement, BlockContainer, IEnumerable`1, Boolean) + 0x26b
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertBlockContainer(BlockContainer, Boolean) + 0x47
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.VisitBlockContainer(BlockContainer) + 0x94
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.Convert(ILInstruction) + 0x5d
			//    at ICSharpCode.Decompiler.CSharp.StatementBuilder.ConvertAsBlock(ILInstruction) + 0x11
			//    at ICSharpCode.Decompiler.CSharp.CSharpDecompiler.DecompileBody(IMethod, EntityDeclaration, DecompileRun, ITypeResolveContext, ExtensionInfo) + 0x426
			// -- continuing with outer exception (ICSharpCode.Decompiler.DecompilerException) --
			// 
		}

		public async Task<bool> CheckForLicenseAsync(string productId)
		{
			string text = GlobalizationPreferences.Languages.FirstOrDefault();
			string deviceFamily = AnalyticsInfo.VersionInfo.DeviceFamily;
			Uri address = new Uri("https://storesdk.dsx.mp.microsoft.com/v8.0/Sdk/products/contentId?market=" + StoreEnvironment.Region + "&locale=" + StoreEnvironment.Culture + "&languages=" + text + "&deviceFamily=" + deviceFamily + "&productIds=" + productId);
			try
			{
				byte[] buffer = new WebClient().DownloadData(address);
				DataContractJsonSerializer dataContractJsonSerializer = new DataContractJsonSerializer(typeof(ContentIdAndKeyIdResponse));
				using MemoryStream resultStream = new MemoryStream(buffer);
				if (dataContractJsonSerializer.ReadObject((Stream)resultStream) is ContentIdAndKeyIdResponse { Items: { } items } contentIdAndKeyIdResponse && items.Length == 1)
				{
					ContentIdAndKeyIdItem contentIdAndKeyIdItem = contentIdAndKeyIdResponse.Items[0];
					if (contentIdAndKeyIdItem != null)
					{
						string[] contentIds = contentIdAndKeyIdItem.ContentIds;
						if (contentIds != null && contentIds.Length == 1)
						{
							string[] keyIds = contentIdAndKeyIdItem.KeyIds;
							if (keyIds != null && keyIds.Length == 1)
							{
								LicenseSatisfactionInfo licenseSatisfactionInfo = ((await Windows.ApplicationModel.Store.LicenseManagement.LicenseManager.GetSatisfactionInfosAsync(contentIdAndKeyIdItem.ContentIds, contentIdAndKeyIdItem.KeyIds))?.LicenseSatisfactionInfos?.FirstOrDefault())?.Value;
								if (licenseSatisfactionInfo != null && licenseSatisfactionInfo.IsSatisfied)
								{
									return true;
								}
							}
						}
					}
				}
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Exception while calling license manager", exception_Details, 82u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WuInstaller.cs", "CheckForLicenseAsync");
			}
			return false;
		}

		public virtual async Task<bool> CheckForUpdatesAsync(string productId)
		{
			AppInstallItem appInstallItem;
			if (ApiInformation.IsMethodPresent(typeof(AppInstallManager).FullName, "SearchForUpdatesAsync", 5u))
			{
				AppUpdateOptions updateOptions = new AppUpdateOptions
				{
					AllowForcedAppRestart = true,
					AutomaticallyDownloadAndInstallUpdateIfFound = false
				};
				appInstallItem = await AppInstallManager.SearchForUpdatesAsync(productId, string.Empty, _asimovLogger.CorrelationVector.Increment(), App.StoreInstallerClientId, updateOptions);
			}
			else
			{
				appInstallItem = await AppInstallManager.SearchForUpdatesAsync(productId, string.Empty, string.Empty, _asimovLogger.CorrelationVector.Increment());
			}
			return appInstallItem != null;
		}

		public virtual async Task<InstallStatus> BeginInstallAsync(string productId, string packageFamilyName, string campaignId, string architecture)
		{
			_ = 1;
			try
			{
				AppInstallItem appInstallItem;
				if (ApiInformation.IsMethodPresent(typeof(AppInstallManager).FullName, "StartProductInstallAsync", 5u))
				{
					AppInstallOptions installOptions = new AppInstallOptions
					{
						LaunchAfterInstall = true,
						AllowForcedAppRestart = true
					};
					IReadOnlyList<AppInstallItem> readOnlyList = await AppInstallManager.StartProductInstallAsync(productId, string.Empty, App.StoreInstallerClientId, _asimovLogger.CorrelationVector.Increment(), installOptions);
					if (readOnlyList == null || !readOnlyList.Any())
					{
						return null;
					}
					appInstallItem = readOnlyList.First();
				}
				else
				{
					appInstallItem = await AppInstallManager.StartAppInstallAsync(productId, string.Empty, repair: false, forceUseOfNonRemovableStorage: false);
					if (appInstallItem == null)
					{
						return null;
					}
				}
				try
				{
					AppInstallManager.MoveToFrontOfDownloadQueue(productId, _asimovLogger.CorrelationVector.Increment());
				}
				catch (Exception ex) when (ex.HResult == -2147483637)
				{
					FireProductEvent(productId, InstallState.Completed);
					return null;
				}
				return new InstallStatus(appInstallItem);
			}
			catch (Exception exception_Details)
			{
				_eventLogger.LogException("Exception while calling StartProductInstallAsync", exception_Details, 157u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WuInstaller.cs", "BeginInstallAsync");
				return null;
			}
		}

		public void CancelInstall(string productId)
		{
			try
			{
				AppInstallManager.Cancel(productId);
			}
			catch (Exception ex) when (ex.HResult == -2147483637)
			{
			}
		}

		public Task<InstallState> GetInstallStateAsync(string productId)
		{
			return Task.Run(() => AppInstallManager.AppInstallItems.Where((AppInstallItem i) => i.ProductId == productId).FirstOrDefault()?.GetCurrentStatus().InstallState.AsPsiInstallState() ?? InstallState.Unknown);
		}

		public virtual Task<InstallStatus> ResumeExistingInstallAsync(string productId)
		{
			return Task.Run(() =>
			{
				foreach (AppInstallItem appInstallItem in AppInstallManager.AppInstallItems)
				{
					if (appInstallItem?.ProductId == productId)
					{
						bool flag;
						switch (appInstallItem.GetCurrentStatus().InstallState)
						{
						case AppInstallState.Paused:
							CancelInstall(productId);
							return (InstallStatus)null;
						case AppInstallState.Pending:
						case AppInstallState.Error:
						case AppInstallState.ReadyToDownload:
							flag = true;
							break;
						default:
							flag = false;
							break;
						}
						if (flag)
						{
							try
							{
								appInstallItem.Restart();
								if (appInstallItem.InstallType == AppInstallType.Update)
								{
									_asimovLogger.PageAction(PageActionBehavior.Update, new TelemetryContentDetails(productId, "", "", "UpdateButton", -18));
								}
								AppInstallManager.MoveToFrontOfDownloadQueue(productId, _asimovLogger.CorrelationVector.Increment());
							}
							catch (Exception ex) when (ex.HResult == -2147483637)
							{
								FireProductEvent(productId, InstallState.Completed);
								return (InstallStatus)null;
							}
						}
						return new InstallStatus(appInstallItem);
					}
				}
				return (InstallStatus)null;
			});
		}

		public virtual async Task<bool> GetProductEntitlementAsync(string productId, string campaignId)
		{
			if (ApiInformation.IsMethodPresent(typeof(AppInstallManager).FullName, "GetFreeUserEntitlementAsync", 3u))
			{
				LinkedEventLogger.Write(new LinkedEventData.PurchaseStartedV4
				{
					type = PurchaseType.Free,
					skuId = string.Empty,
					availabilityId = string.Empty,
					price = 0.0,
					provider = PurchaseExperienceProvider.Unknown
				}, LinkedEventContextFactory.GetProductAndPageAndContentContext);
				string exceptionMessage = string.Empty;
				GetEntitlementResult getEntitlementResult;
				try
				{
					getEntitlementResult = await AppInstallManager.GetFreeUserEntitlementAsync(productId, campaignId, _asimovLogger.CorrelationVector.Increment());
				}
				catch (Exception ex)
				{
					_eventLogger.LogException("Exception while getting user entitlement", ex, 266u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WuInstaller.cs", "GetProductEntitlementAsync");
					exceptionMessage = ex.Message;
					getEntitlementResult = null;
				}
				if (getEntitlementResult == null || getEntitlementResult.Status != GetEntitlementStatus.Succeeded)
				{
					try
					{
						getEntitlementResult = await AppInstallManager.GetFreeDeviceEntitlementAsync(productId, campaignId, _asimovLogger.CorrelationVector.Increment());
					}
					catch (Exception ex2)
					{
						_eventLogger.LogException("Exception while getting device entitlement", ex2, 279u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\WuInstaller.cs", "GetProductEntitlementAsync");
						exceptionMessage = ex2.Message;
						getEntitlementResult = null;
					}
					if (getEntitlementResult == null || getEntitlementResult.Status != GetEntitlementStatus.Succeeded)
					{
						LinkedEventLogger.Write(new LinkedEventData.PurchaseFailedV3
						{
							err = ErrorInfo.FromMessage(getEntitlementResult?.Status.ToString() ?? exceptionMessage),
							result = CompletionType.Failed,
							orderId = string.Empty
						}, LinkedEventContextFactory.GetProductAndPageAndContentAndPurchaseContext);
						return false;
					}
				}
				_asimovLogger.PurchaseBegin();
				LinkedEventLogger.Write(new LinkedEventData.PurchaseCompletedV3
				{
					result = CompletionType.Succeeded,
					orderId = string.Empty,
					paymentFamily = string.Empty,
					paymentType = string.Empty,
					rewardsUsed = false,
					giftCardUsed = false,
					provider = PurchaseExperienceProvider.Unknown
				}, LinkedEventContextFactory.GetProductAndPageAndContentAndPurchaseContext);
				_asimovLogger.PurchaseOrderFulfillment("Success", getEntitlementResult.Status.ToString());
				return true;
			}
			return false;
		}

		protected virtual void OnItemStatusChanged(AppInstallManager sender, AppInstallManagerItemEventArgs args)
		{
			if (args?.Item != null)
			{
				InstallStatusUpdate?.Invoke(this, new InstallStatusUpdateEventArgs(new InstallStatus(args.Item)));
			}
		}

		[DllImport("kernel32.dll")]
		private static extern IntPtr GetPackagesByPackageFamily([In][MarshalAs(UnmanagedType.LPWStr)] string packageFamilyName, [In][Out] ref uint count, [Optional][Out] string[] packageFullNames, [In][Out] ref uint bufferLength, [Optional][Out] char[] buffer);

		public virtual Task<bool> IsProductInstalled(string productId, string packageFamilyName)
		{
			return Task.Run(() =>
			{
				try
				{
					uint count = 0u;
					uint bufferLength = 0u;
					return Task.FromResult(GetPackagesByPackageFamily(packageFamilyName, ref count, null, ref bufferLength).ToInt32() == 122 && count != 0);
				}
				catch
				{
					return Task.FromResult(result: false);
				}
			});
		}

		protected void FireProductEvent(string productId, InstallState state)
		{
			InstallStatus status = new InstallStatus(productId, state);
			InstallStatusUpdate?.Invoke(this, new InstallStatusUpdateEventArgs(status));
		}
	}
	public sealed class ShellExecuteException : Exception
	{
		public uint ReturnCode { get; }

		public ShellExecuteException(uint returnCode)
		{
			HResult = WPMErrors.ShellExecuteInstallFailed;
			ReturnCode = returnCode;
		}
	}
	public static class WPMErrors
	{
		public const byte Severity = 1;

		public const ushort Facility = 2581;

		public const int RebootRequiredToFinish = -1978334967;

		public const int RebootRequiredToInstall = -1978334966;

		public const int RebootInitated = -1978334965;

		public static int InternalError { get; } = MakeHResult(1, 2581, 1);

		public static int InvalidClArguments { get; } = MakeHResult(1, 2581, 2);

		public static int CommandFailed { get; } = MakeHResult(1, 2581, 3);

		public static int ManifestFailed { get; } = MakeHResult(1, 2581, 4);

		public static int ControlSignalReveived { get; } = MakeHResult(1, 2581, 5);

		public static int ShellExecuteInstallFailed { get; } = MakeHResult(1, 2581, 6);

		public static int UnsupportedManifestVersion { get; } = MakeHResult(1, 2581, 7);

		public static int DownloadFailed { get; } = MakeHResult(1, 2581, 8);

		public static int CannotWriteToUplevelIndex { get; } = MakeHResult(1, 2581, 9);

		public static int IndexIntegrityCompromised { get; } = MakeHResult(1, 2581, 10);

		public static int SourcesInvalid { get; } = MakeHResult(1, 2581, 11);

		public static int SourceNameAlreadyExits { get; } = MakeHResult(1, 2581, 12);

		public static int InvalidSourceType { get; } = MakeHResult(1, 2581, 13);

		public static int PackageIsBundle { get; } = MakeHResult(1, 2581, 14);

		public static int SourceDataMissing { get; } = MakeHResult(1, 2581, 15);

		public static int NoApplicableInstaller { get; } = MakeHResult(1, 2581, 16);

		public static int HashMismatch { get; } = MakeHResult(1, 2581, 17);

		public static int SourceNameDoesNotExist { get; } = MakeHResult(1, 2581, 18);

		public static int SourceArgumentAlreadyExists { get; } = MakeHResult(1, 2581, 19);

		public static int NoApplicationsFound { get; } = MakeHResult(1, 2581, 20);

		public static int NoSourcesDefined { get; } = MakeHResult(1, 2581, 21);

		public static int MultipleApplcationsFound { get; } = MakeHResult(1, 2581, 22);

		public static int NoManifestFound { get; } = MakeHResult(1, 2581, 23);

		public static int ExtensionPublicFailed { get; } = MakeHResult(1, 2581, 24);

		public static int CommandRequiresAdministator { get; } = MakeHResult(1, 2581, 25);

		public static int SourceNotSecure { get; } = MakeHResult(1, 2581, 26);

		public static int MicrosoftStoreBlockedByPolicy { get; } = MakeHResult(1, 2581, 27);

		public static int MicrosoftStoreAppBlockedByPolicy { get; } = MakeHResult(1, 2581, 28);

		public static int ExperimentalFeatureDisabled { get; } = MakeHResult(1, 2581, 29);

		public static int MicrosoftStoreInstallFailed { get; } = MakeHResult(1, 2581, 30);

		public static int CompleteInputBad { get; } = MakeHResult(1, 2581, 31);

		public static int YamlInitializationFailed { get; } = MakeHResult(1, 2581, 32);

		public static int YamlInvalidMappingKey { get; } = MakeHResult(1, 2581, 33);

		public static int YamlDuplicateMappingKey { get; } = MakeHResult(1, 2581, 34);

		public static int YamlInvalidOperation { get; } = MakeHResult(1, 2581, 35);

		public static int YamlDocumentationBuildFailed { get; } = MakeHResult(1, 2581, 36);

		public static int YamlInvalidEmitterState { get; } = MakeHResult(1, 2581, 37);

		public static int YamlInvalidData { get; } = MakeHResult(1, 2581, 38);

		public static int LibYamlError { get; } = MakeHResult(1, 2581, 39);

		public static int ManifestValidationWarning { get; } = MakeHResult(1, 2581, 40);

		public static int ManifestValidationFailure { get; } = MakeHResult(1, 2581, 41);

		public static int InvalidManifest { get; } = MakeHResult(1, 2581, 42);

		public static int UpdateNotApplicable { get; } = MakeHResult(1, 2581, 43);

		public static int UpdateAllHasFailure { get; } = MakeHResult(1, 2581, 44);

		public static int InstallerSecurityCheckFailed { get; } = MakeHResult(1, 2581, 45);

		public static int DownloadSizeMismatch { get; } = MakeHResult(1, 2581, 46);

		public static int NoUninstallInfomationFound { get; } = MakeHResult(1, 2581, 47);

		public static int ExecuteUninstallCommandFailed { get; } = MakeHResult(1, 2581, 48);

		public static int IcuBreakIteratorError { get; } = MakeHResult(1, 2581, 49);

		public static int IcuCasemapError { get; } = MakeHResult(1, 2581, 50);

		public static int IcuRegexError { get; } = MakeHResult(1, 2581, 51);

		public static int ImportInstallFailed { get; } = MakeHResult(1, 2581, 52);

		public static int NotAllPackagesFound { get; } = MakeHResult(1, 2581, 53);

		public static int JsonInvalidFile { get; } = MakeHResult(1, 2581, 54);

		public static int SourceNotRemote { get; } = MakeHResult(1, 2581, 55);

		public static int UnsupportedRestSource { get; } = MakeHResult(1, 2581, 56);

		public static int RestSourceInvalidData { get; } = MakeHResult(1, 2581, 57);

		public static int BlockedByPolicy { get; } = MakeHResult(1, 2581, 58);

		public static int RestSourceInternalError { get; } = MakeHResult(1, 2581, 59);

		public static int RestSourceInvalidUrl { get; } = MakeHResult(1, 2581, 60);

		public static int RestSourceUnsupportedMimeType { get; } = MakeHResult(1, 2581, 61);

		public static int RestSourceInvalidVersion { get; } = MakeHResult(1, 2581, 62);

		public static int SourceDataIntegrityFailure { get; } = MakeHResult(1, 2581, 63);

		public static int StreamReadFailure { get; } = MakeHResult(1, 2581, 64);

		public static int PackageAgreementsNotAccepted { get; } = MakeHResult(1, 2581, 65);

		public static int PromptInputError { get; } = MakeHResult(1, 2581, 66);

		public static int UnsupportedSourceRequest { get; } = MakeHResult(1, 2581, 67);

		public static int RestSourceEndPointNotFound { get; } = MakeHResult(1, 2581, 68);

		public static int SourceOpenFailed { get; } = MakeHResult(1, 2581, 69);

		public static int SourceAgreementsNotAccepted { get; } = MakeHResult(1, 2581, 70);

		public static int CustomHeaderExceedsMaxLength { get; } = MakeHResult(1, 2581, 71);

		public static int MissingResourceFile { get; } = MakeHResult(1, 2581, 72);

		public static int MsiInstallFailed { get; } = MakeHResult(1, 2581, 73);

		public static int InvalidMsiExecuteArgument { get; } = MakeHResult(1, 2581, 74);

		public static int FailedToOpenAllSources { get; } = MakeHResult(1, 2581, 75);

		public static int DependenciesValidationFailed { get; } = MakeHResult(1, 2581, 76);

		public static int MissingPackage { get; } = MakeHResult(1, 2581, 77);

		public static int InvalidTableColumn { get; } = MakeHResult(1, 2581, 78);

		public static int UpgradeVersionNotNewer { get; } = MakeHResult(1, 2581, 79);

		public static int UpgradeVersionUnknown { get; } = MakeHResult(1, 2581, 80);

		public static int PackageInUse { get; } = MakeHResult(1, 2581, 257);

		public static int InstallInProgress { get; } = MakeHResult(1, 2581, 258);

		public static int FileInUse { get; } = MakeHResult(1, 2581, 259);

		public static int MissingDependency { get; } = MakeHResult(1, 2581, 260);

		public static int DiskFull { get; } = MakeHResult(1, 2581, 261);

		public static int InsufficientMemory { get; } = MakeHResult(1, 2581, 262);

		public static int NoNetwork { get; } = MakeHResult(1, 2581, 263);

		public static int ContactSupport { get; } = MakeHResult(1, 2581, 264);

		public static int CancelledByUser { get; } = MakeHResult(1, 2581, 268);

		public static int AlreadyInstall { get; } = MakeHResult(1, 2581, 269);

		public static int Downgrade { get; } = MakeHResult(1, 2581, 270);

		public static int InstallBlockedByPolicy { get; } = MakeHResult(1, 2581, 271);

		public static int Dependencies { get; } = MakeHResult(1, 2581, 272);

		public static bool IsWindowsPackageManagerError(int hresult)
		{
			return ((hresult >>> 16) & 0x1FFF) == 2581;
		}

		private static int MakeHResult(byte severity, ushort facility, ushort value)
		{
			return (severity << 31) | (facility << 16) | value;
		}
	}
}
namespace StoreInstaller.Acquisition.PackageRetrieval
{
	internal readonly record struct DownloadedPackage(string LocalPath, PackageInfo Package, FileStream Lease);
	internal readonly record struct DownloadSet(DownloadedPackage Main, IReadOnlyList<DownloadedPackage> Frameworks) : IDisposable
	{
		public void Dispose()
		{
			Main.Lease?.Dispose();
			if (Frameworks == null)
			{
				return;
			}
			foreach (DownloadedPackage framework in Frameworks)
			{
				framework.Lease?.Dispose();
			}
		}
	}
	internal interface IPackageDownloader
	{
		Task<DownloadSet> DownloadAllAsync(PackageInfo mainPackage, IReadOnlyList<PackageInfo> frameworks, string destDir, CancellationToken cancellationToken, Action<int, double> onSlotProgress = null);
	}
	internal interface IPackageManagerDeployer
	{
		bool IsPackageInstalled(string productId, string packageFamilyName);

		bool IsDependencySatisfied(string productId, string packageFullName);

		Task<int> DeployLocalFileAsync(string localFilePath, string productId, string packageFullName, bool isDependency, CancellationToken cancellationToken, Action<double> onProgress = null);
	}
	internal interface IPackageRetrievalClient
	{
		Task<(PackageDownloadInfo? Package, int HResult)> ResolveAsync(string productId, CancellationToken cancellationToken);
	}
	internal class PackageDownloader : IPackageDownloader
	{
		private const string LogTag = "PackageDownloader";

		private const int BufferSize = 1048576;

		private const int ProgressReportIntervalMilliseconds = 250;

		private static readonly string[] PackageExtensions = new string[4] { ".msix", ".appx", ".msixbundle", ".appxbundle" };

		private readonly StoreEventLogger _eventLogger;

		public PackageDownloader(StoreEventLogger eventLogger)
		{
			_eventLogger = eventLogger;
		}

		public async Task<DownloadSet> DownloadAllAsync(PackageInfo mainPackage, IReadOnlyList<PackageInfo> frameworks, string destDir, CancellationToken cancellationToken, Action<int, double> onSlotProgress = null)
		{
			if (frameworks == null)
			{
				frameworks = Array.Empty<PackageInfo>();
			}
			int mainSlot;
			int frameworkCount = (mainSlot = frameworks.Count);
			Directory.CreateDirectory(destDir);
			_eventLogger?.LogInformation(string.Format("{0}.DownloadAllAsync: downloading main package {1} + {2} framework(s) in parallel into {3}.", "PackageDownloader", mainPackage.FullName, frameworkCount, destDir), 62u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageDownloader.cs", "DownloadAllAsync");
			Task<DownloadedPackage> mainTask = DownloadOneCoreAsync(mainPackage, destDir, cancellationToken, (onSlotProgress == null) ? null : ((Action<double>)((double percent) =>
			{
				onSlotProgress(mainSlot, percent);
			})));
			DownloadedPackage?[] frameworkSlots = new DownloadedPackage?[frameworkCount];
			List<Task> list = new List<Task>(frameworkCount + 1) { mainTask };
			for (int num = 0; num < frameworkCount; num++)
			{
				int num2 = num;
				PackageInfo framework = frameworks[num2];
				list.Add(DownloadFrameworkIntoSlotAsync(framework, destDir, num2, frameworkSlots, cancellationToken, onSlotProgress));
			}
			try
			{
				await Task.WhenAll(list).ConfigureAwait(continueOnCapturedContext: false);
			}
			catch
			{
				if (mainTask.Status == TaskStatus.RanToCompletion)
				{
					mainTask.Result.Lease?.Dispose();
				}
				for (int num3 = 0; num3 < frameworkCount; num3++)
				{
					frameworkSlots[num3]?.Lease?.Dispose();
				}
				throw;
			}
			DownloadedPackage main = await mainTask.ConfigureAwait(continueOnCapturedContext: false);
			List<DownloadedPackage> list2 = new List<DownloadedPackage>(frameworkCount);
			for (int num4 = 0; num4 < frameworkCount; num4++)
			{
				DownloadedPackage? downloadedPackage = frameworkSlots[num4];
				if (downloadedPackage.HasValue)
				{
					DownloadedPackage valueOrDefault = downloadedPackage.GetValueOrDefault();
					list2.Add(valueOrDefault);
				}
			}
			_eventLogger?.LogInformation(string.Format("{0}.DownloadAllAsync: downloaded main package + {1}/{2} framework(s) for {3}.", "PackageDownloader", list2.Count, frameworkCount, mainPackage.FullName), 128u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageDownloader.cs", "DownloadAllAsync");
			return new DownloadSet(main, list2);
		}

		private async Task DownloadFrameworkIntoSlotAsync(PackageInfo framework, string destDir, int slot, DownloadedPackage?[] slots, CancellationToken cancellationToken, Action<int, double> onSlotProgress)
		{
			try
			{
				int num = slot;
				slots[num] = await DownloadOneCoreAsync(framework, destDir, cancellationToken, (onSlotProgress == null) ? null : ((Action<double>)((double percent) =>
				{
					onSlotProgress(slot, percent);
				}))).ConfigureAwait(continueOnCapturedContext: false);
			}
			catch (OperationCanceledException)
			{
				throw;
			}
			catch (Exception exception_Details)
			{
				_eventLogger?.LogException(string.Format("{0}.DownloadAllAsync: framework download failed for {1} (slot {2}); omitting (best-effort).", "PackageDownloader", framework.FullName, slot), exception_Details, 159u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageDownloader.cs", "DownloadFrameworkIntoSlotAsync");
			}
		}

		protected virtual async Task<DownloadedPackage> DownloadOneCoreAsync(PackageInfo package, string destDir, CancellationToken cancellationToken, Action<double> onProgress)
		{
			Uri uri = package.Uri;
			long expectedSizeInBytes = package.SizeInBytes;
			bool haveExpectedSize = expectedSizeInBytes > 0;
			string label = (string.IsNullOrEmpty(package.FullName) ? "<unknown>" : package.FullName);
			Directory.CreateDirectory(destDir);
			string tempPath = System.IO.Path.Combine(destDir, $"{Guid.NewGuid():N}{PickExtension(uri)}");
			_eventLogger?.LogInformation(string.Format("{0}.DownloadOneAsync: downloading {1} (expectedBytes={2}, host={3}, path={4}).", "PackageDownloader", label, expectedSizeInBytes, uri.Host, uri.AbsolutePath), 192u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageDownloader.cs", "DownloadOneCoreAsync");
			try
			{
				long downloadedBytes = 0L;
				Stopwatch progressStopwatch = ((onProgress == null) ? null : Stopwatch.StartNew());
				long nextProgressReportMilliseconds = 0L;
				using (HttpClient client = new HttpClient())
				{
					using HttpResponseMessage response = await client.GetAsync(uri, HttpCompletionOption.ResponseHeadersRead).AsTask(cancellationToken).ConfigureAwait(continueOnCapturedContext: false);
					response.EnsureSuccessStatusCode();
					ulong? contentLength = response.Content.Headers.ContentLength;
					if (haveExpectedSize && contentLength.HasValue && contentLength.Value != (ulong)expectedSizeInBytes)
					{
						_eventLogger?.LogWarning(string.Format("{0}.DownloadOneAsync: Content-Length ({1}) differs from PRS size ({2}) for {3}; continuing (OS verifies integrity at install).", "PackageDownloader", contentLength.Value, expectedSizeInBytes, label), 218u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageDownloader.cs", "DownloadOneCoreAsync");
					}
					else if (haveExpectedSize && !contentLength.HasValue)
					{
						_eventLogger?.LogInformation(string.Format("{0}.DownloadOneAsync: response has no Content-Length for {1} (PRS size {2}).", "PackageDownloader", label, expectedSizeInBytes), 223u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageDownloader.cs", "DownloadOneCoreAsync");
					}
					using Stream input = (await response.Content.ReadAsInputStreamAsync().AsTask(cancellationToken).ConfigureAwait(continueOnCapturedContext: false)).AsStreamForRead();
					using FileStream output = new FileStream(tempPath, FileMode.CreateNew, FileAccess.Write, FileShare.None, 1048576, useAsync: true);
					byte[] buffer = new byte[1048576];
					while (true)
					{
						int num;
						int bytesRead = (num = await input.ReadAsync(buffer, 0, buffer.Length, cancellationToken).ConfigureAwait(continueOnCapturedContext: false));
						if (num <= 0)
						{
							break;
						}
						await output.WriteAsync(buffer, 0, bytesRead, cancellationToken).ConfigureAwait(continueOnCapturedContext: false);
						downloadedBytes += bytesRead;
						if (haveExpectedSize && downloadedBytes < expectedSizeInBytes && onProgress != null && ShouldReportProgress(progressStopwatch.ElapsedMilliseconds, ref nextProgressReportMilliseconds))
						{
							onProgress(Math.Min(100.0, (double)downloadedBytes * 100.0 / (double)expectedSizeInBytes));
						}
					}
					await output.FlushAsync(cancellationToken).ConfigureAwait(continueOnCapturedContext: false);
				}
				if (haveExpectedSize && downloadedBytes != expectedSizeInBytes)
				{
					_eventLogger?.LogWarning(string.Format("{0}.DownloadOneAsync: downloaded {1} bytes for {2} but PRS size was {3}; continuing (OS verifies integrity at install).", "PackageDownloader", downloadedBytes, label, expectedSizeInBytes), 263u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageDownloader.cs", "DownloadOneCoreAsync");
				}
				FileStream lease = new FileStream(tempPath, FileMode.Open, FileAccess.Read, FileShare.Read, 1048576, FileOptions.None);
				onProgress?.Invoke(100.0);
				_eventLogger?.LogInformation(string.Format("{0}.DownloadOneAsync: downloaded {1} bytes for {2} to {3} (deny-write lease held).", "PackageDownloader", downloadedBytes, label, tempPath), 274u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageDownloader.cs", "DownloadOneCoreAsync");
				return new DownloadedPackage(tempPath, package, lease);
			}
			catch (PathTooLongException ex)
			{
				_eventLogger?.LogError("PackageDownloader.DownloadOneAsync: destination path too long for " + label + " " + $"(pathLen={tempPath.Length}, dirLen={destDir.Length}): {tempPath}", ex.HResult, 283u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageDownloader.cs", "DownloadOneCoreAsync");
				TryDeleteFile(tempPath);
				throw;
			}
			catch
			{
				TryDeleteFile(tempPath);
				throw;
			}
		}

		internal static bool ShouldReportProgress(long elapsedMilliseconds, ref long nextReportMilliseconds)
		{
			if (elapsedMilliseconds < nextReportMilliseconds)
			{
				return false;
			}
			nextReportMilliseconds = elapsedMilliseconds + 250;
			return true;
		}

		internal static string PickExtension(Uri uri)
		{
			string text = (((object)uri == null) ? string.Empty : System.IO.Path.GetExtension(uri.AbsolutePath));
			if (!PackageExtensions.Contains(text, StringComparer.OrdinalIgnoreCase))
			{
				return ".msix";
			}
			return text;
		}

		private void TryDeleteFile(string path)
		{
			try
			{
				File.Delete(path);
			}
			catch (IOException exception_Details)
			{
				_eventLogger?.LogException("PackageDownloader.DownloadOneAsync: could not delete partial download " + path + ".", exception_Details, 329u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageDownloader.cs", "TryDeleteFile");
			}
			catch (UnauthorizedAccessException exception_Details2)
			{
				_eventLogger?.LogException("PackageDownloader.DownloadOneAsync: access denied deleting partial download " + path + ".", exception_Details2, 333u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageDownloader.cs", "TryDeleteFile");
			}
		}
	}
	internal readonly struct PackageDownloadInfo(PackageInfo mainPackage, IReadOnlyList<PackageInfo> dependencies)
	{
		public PackageInfo MainPackage { get; } = mainPackage;

		public IReadOnlyList<PackageInfo> Dependencies { get; } = dependencies ?? Array.Empty<PackageInfo>();
	}
	internal readonly record struct PackageInfo(Uri Uri, long SizeInBytes, string FullName, bool IsMainPackage = false);
	internal sealed class PackageManagerDeployer : IPackageManagerDeployer
	{
		private const string LogTag = "PackageManagerDeployer";

		private const string CodexProductId = "9PLM9XGG6VKS";

		private const int ERROR_PACKAGE_ALREADY_EXISTS = -2147009285;

		private const int ERROR_INSTALL_PACKAGE_DOWNGRADE = -2147009274;

		private const int ERROR_INSTALL_RESOURCES_IN_USE = -2147009278;

		private const int E_FAIL = -2147467259;

		private readonly StoreEventLogger _eventLogger;

		private readonly PackageManager _packageManager = new PackageManager();

		public PackageManagerDeployer(StoreEventLogger eventLogger)
		{
			_eventLogger = eventLogger;
		}

		public bool IsPackageInstalled(string productId, string packageFamilyName)
		{
			if (string.IsNullOrEmpty(packageFamilyName))
			{
				_eventLogger?.LogVerbose("PackageManagerDeployer.IsPackageInstalled: no packageFamilyName for " + productId + "; treating as not installed.", 61u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "IsPackageInstalled");
				return false;
			}
			try
			{
				bool flag = _packageManager.FindPackagesForUser(string.Empty, packageFamilyName).Any();
				_eventLogger?.LogVerbose(string.Format("{0}.IsPackageInstalled: {1} (pfn={2}) installed={3}.", "PackageManagerDeployer", productId, packageFamilyName, flag), 68u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "IsPackageInstalled");
				return flag;
			}
			catch (Exception exception_Details)
			{
				_eventLogger?.LogException("PackageManagerDeployer.IsPackageInstalled: FindPackagesForUser failed for " + productId + " (pfn=" + packageFamilyName + ").", exception_Details, 73u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "IsPackageInstalled");
				return false;
			}
		}

		public bool IsDependencySatisfied(string productId, string packageFullName)
		{
			if (!TryParsePackageIdentity(packageFullName, out var familyName, out var architecture, out var version))
			{
				_eventLogger?.LogVerbose("PackageManagerDeployer.IsDependencySatisfied: cannot parse full name '" + packageFullName + "' for " + productId + "; will attempt deploy.", 91u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "IsDependencySatisfied");
				return false;
			}
			try
			{
				foreach (Package item in _packageManager.FindPackagesForUser(string.Empty, familyName))
				{
					if (string.Equals(item.Id.Architecture.ToString(), architecture, StringComparison.OrdinalIgnoreCase))
					{
						PackageVersion version2 = item.Id.Version;
						Version version3 = new Version(version2.Major, version2.Minor, version2.Build, version2.Revision);
						if (version3 >= version)
						{
							_eventLogger?.LogVerbose(string.Format("{0}.IsDependencySatisfied: {1} {2} ({3}) satisfied - installed {4} >= offered {5}.", "PackageManagerDeployer", productId, familyName, architecture, version3, version), 108u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "IsDependencySatisfied");
							return true;
						}
					}
				}
			}
			catch (Exception exception_Details)
			{
				_eventLogger?.LogException("PackageManagerDeployer.IsDependencySatisfied: lookup failed for " + productId + " (fullName=" + packageFullName + "); will attempt deploy.", exception_Details, 115u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "IsDependencySatisfied");
				return false;
			}
			return false;
		}

		internal static bool TryParsePackageIdentity(string packageFullName, out string familyName, out string architecture, out Version version)
		{
			familyName = null;
			architecture = null;
			version = null;
			if (string.IsNullOrEmpty(packageFullName))
			{
				return false;
			}
			string text = packageFullName;
			string[] array = new string[4] { ".msixbundle", ".appxbundle", ".msix", ".appx" };
			foreach (string text2 in array)
			{
				if (text.EndsWith(text2, StringComparison.OrdinalIgnoreCase))
				{
					text = text.Substring(0, text.Length - text2.Length);
					break;
				}
			}
			string[] array2 = text.Split('_');
			if (array2.Length < 5 || !Version.TryParse(array2[1], out var result))
			{
				return false;
			}
			familyName = array2[0] + "_" + array2[4];
			architecture = array2[2];
			version = result;
			return true;
		}

		internal static bool ShouldDownloadBeforeDeploy(string productId, bool isDependency)
		{
			if (!isDependency)
			{
				return string.Equals(productId, "9PLM9XGG6VKS", StringComparison.OrdinalIgnoreCase);
			}
			return false;
		}

		public async Task<int> DeployLocalFileAsync(string localFilePath, string productId, string packageFullName, bool isDependency, CancellationToken cancellationToken, Action<double> onProgress = null)
		{
			string text = (isDependency ? "dependency" : "main");
			string pkg = (string.IsNullOrEmpty(packageFullName) ? "<unknown>" : packageFullName);
			if (string.IsNullOrEmpty(localFilePath) || !File.Exists(localFilePath))
			{
				_eventLogger?.LogError("PackageManagerDeployer.DeployLocalFileAsync: " + text + " package file missing for " + productId + " (pkg=" + pkg + ", path=" + (localFilePath ?? "<null>") + ").", -1, 214u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "DeployLocalFileAsync");
				return (!isDependency) ? (-2147467259) : 0;
			}
			Uri fileUri = new Uri(localFilePath, UriKind.Absolute);
			try
			{
				IAsyncOperationWithProgress<DeploymentResult, DeploymentProgress> operation;
				string deploymentSource;
				if (ShouldDownloadBeforeDeploy(productId, isDependency))
				{
					operation = _packageManager.AddPackageAsync(fileUri, Enumerable.Empty<Uri>(), DeploymentOptions.None);
					deploymentSource = "local file (Codex AddPackageAsync)";
				}
				else
				{
					operation = _packageManager.AddPackageByUriAsync(fileUri, new AddPackageOptions());
					deploymentSource = "local file:// (AddPackageByUriAsync)";
				}
				return await AwaitDeploymentAsync(operation, fileUri, productId, pkg, text, isDependency, cancellationToken, onProgress, deploymentSource).ConfigureAwait(continueOnCapturedContext: false);
			}
			catch (OperationCanceledException)
			{
				throw;
			}
			catch (Exception ex2)
			{
				if (isDependency)
				{
					_eventLogger?.LogException("PackageManagerDeployer.DeployLocalFileAsync: dependency install threw for " + productId + " (pkg=" + pkg + ", path=" + fileUri.AbsolutePath + "); treating as non-fatal (already present / in use).", ex2, 278u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "DeployLocalFileAsync");
					return 0;
				}
				_eventLogger?.LogException("PackageManagerDeployer.DeployLocalFileAsync: main install threw for " + productId + " (pkg=" + pkg + ", path=" + fileUri.AbsolutePath + ").", ex2, 283u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "DeployLocalFileAsync");
				return (ex2.HResult != 0) ? ex2.HResult : (-2147467259);
			}
		}

		private async Task<int> AwaitDeploymentAsync(IAsyncOperationWithProgress<DeploymentResult, DeploymentProgress> operation, Uri fileUri, string productId, string packageFullName, string kind, bool isDependency, CancellationToken cancellationToken, Action<double> onProgress, string deploymentSource)
		{
			operation.Progress = (IAsyncOperationWithProgress<DeploymentResult, DeploymentProgress> _, DeploymentProgress progress) =>
			{
				onProgress?.Invoke(progress.percentage);
			};
			using (cancellationToken.Register(() =>
			{
				try
				{
					operation.Cancel();
				}
				catch
				{
				}
			}))
			{
				DeploymentResult deploymentResult = await operation;
				if (deploymentResult.ExtendedErrorCode == null)
				{
					_eventLogger?.LogVerbose("PackageManagerDeployer.DeployLocalFileAsync: " + kind + " installed for " + productId + " from " + deploymentSource + " (pkg=" + packageFullName + ", path=" + fileUri.AbsolutePath + ").", 306u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "AwaitDeploymentAsync");
					return 0;
				}
				int hResult = deploymentResult.ExtendedErrorCode.HResult;
				if (isDependency && (hResult == -2147009285 || hResult == -2147009274 || hResult == -2147009278))
				{
					_eventLogger?.LogInformation(string.Format("{0}.DeployLocalFileAsync: dependency already satisfied for {1} (pkg={2}, hr=0x{3:X8}, path={4}); continuing.", "PackageManagerDeployer", productId, packageFullName, hResult, fileUri.AbsolutePath), 313u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "AwaitDeploymentAsync");
					return 0;
				}
				_eventLogger?.LogError(string.Format("{0}.DeployLocalFileAsync: {1} install failed for {2} from {3} (pkg={4}, hr=0x{5:X8}, path={6}): {7}", "PackageManagerDeployer", kind, productId, deploymentSource, packageFullName, hResult, fileUri.AbsolutePath, deploymentResult.ErrorText), -1, 317u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "AwaitDeploymentAsync");
				_eventLogger?.LogException("PackageManagerDeployer.DeployLocalFileAsync: " + kind + " install ExtendedErrorCode for " + productId + " (pkg=" + packageFullName + ").", deploymentResult.ExtendedErrorCode, 318u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageManagerDeployer.cs", "AwaitDeploymentAsync");
				return (!isDependency) ? ((hResult != 0) ? hResult : (-2147467259)) : 0;
			}
		}
	}
	internal sealed class PackageRetrievalClient : IPackageRetrievalClient
	{
		private const string PackagesEndpoint = "https://sfdataservice.microsoft.com/package-retrieval/Packages";

		private const string LogTag = "PackageRetrievalClient";

		private const int S_OK = 0;

		private const int E_INVALIDARG = -2147024809;

		private const int ProductNotFound = -2147023728;

		private const int ResponseDeserializeFailed = -2147024883;

		private const int ResponseMissingMainPackage = -2147024664;

		private const int MainPackageUrlInvalid = -2146697214;

		private const int MainPackageUrlUnsupportedScheme = -2146697209;

		private readonly StoreEventLogger _eventLogger;

		public PackageRetrievalClient(StoreEventLogger eventLogger)
		{
			_eventLogger = eventLogger;
		}

		public async Task<(PackageDownloadInfo? Package, int HResult)> ResolveAsync(string productId, CancellationToken cancellationToken)
		{
			if (string.IsNullOrWhiteSpace(productId))
			{
				_eventLogger?.LogWarning("PackageRetrievalClient.ResolveAsync: productId is null/empty; cannot resolve.", 72u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
				return (Package: null, HResult: -2147024809);
			}
			string text = ResolveArchitecture(productId);
			string deviceFamily = AnalyticsInfo.VersionInfo.DeviceFamily;
			long num = ParsePlatformVersion(AnalyticsInfo.VersionInfo.DeviceFamilyVersion, productId);
			string text2 = "https://sfdataservice.microsoft.com/package-retrieval/Packages?productId=" + Uri.EscapeDataString(productId) + "&architecture=" + Uri.EscapeDataString(text) + "&platformName=" + Uri.EscapeDataString(deviceFamily) + $"&platformVersion={num}";
			_eventLogger?.LogInformation(string.Format("{0}.ResolveAsync: resolving {1} (architecture={2}, platform={3}, platformVersion={4}).", "PackageRetrievalClient", productId, text, deviceFamily, num), 87u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
			_eventLogger?.LogVerbose("PackageRetrievalClient.ResolveAsync: GET " + text2, 89u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
			byte[] array;
			using (HttpClient client = new HttpClient())
			{
				HttpResponseMessage httpResponseMessage;
				try
				{
					httpResponseMessage = await client.GetAsync(new Uri(text2)).AsTask(cancellationToken).ConfigureAwait(continueOnCapturedContext: false);
				}
				catch (Exception innerException) when (cancellationToken.IsCancellationRequested)
				{
					_eventLogger?.LogInformation("PackageRetrievalClient.ResolveAsync: resolve canceled for " + productId + ".", 103u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
					throw new OperationCanceledException("PackageRetrievalClient.ResolveAsync: resolve canceled", innerException, cancellationToken);
				}
				catch (Exception exception_Details)
				{
					_eventLogger?.LogException("PackageRetrievalClient.ResolveAsync: HTTP GET failed for " + productId + ".", exception_Details, 108u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
					throw;
				}
				using (httpResponseMessage)
				{
					if (httpResponseMessage.StatusCode == Windows.Web.Http.HttpStatusCode.NotFound)
					{
						_eventLogger?.LogWarning("PackageRetrievalClient.ResolveAsync: 404 for " + productId + " — not in this endpoint's catalog.", 118u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
						return (Package: null, HResult: -2147023728);
					}
					if (httpResponseMessage.StatusCode == Windows.Web.Http.HttpStatusCode.NoContent)
					{
						_eventLogger?.LogWarning("PackageRetrievalClient.ResolveAsync: 204 No Content for " + productId + " — no package available.", 128u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
						return (Package: null, HResult: -2147023728);
					}
					if (!httpResponseMessage.IsSuccessStatusCode)
					{
						_eventLogger?.LogError(string.Format("{0}.ResolveAsync: PRS returned HTTP {1} for {2}.", "PackageRetrievalClient", (int)httpResponseMessage.StatusCode, productId), -1, 134u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
						httpResponseMessage.EnsureSuccessStatusCode();
					}
					array = (await httpResponseMessage.Content.ReadAsBufferAsync().AsTask(cancellationToken).ConfigureAwait(continueOnCapturedContext: false)).ToArray();
					_eventLogger?.LogVerbose(string.Format("{0}.ResolveAsync: received {1} bytes for {2}.", "PackageRetrievalClient", array.Length, productId), 140u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
				}
			}
			if (array.Length == 0)
			{
				_eventLogger?.LogWarning("PackageRetrievalClient.ResolveAsync: empty response body for " + productId + " — no package available.", 148u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
				return (Package: null, HResult: -2147023728);
			}
			PackageWithDependenciesDto packageWithDependenciesDto;
			try
			{
				using MemoryStream stream = new MemoryStream(array);
				packageWithDependenciesDto = new DataContractJsonSerializer(typeof(PackageWithDependenciesDto)).ReadObject((Stream)stream) as PackageWithDependenciesDto;
			}
			catch (Exception exception_Details2)
			{
				_eventLogger?.LogException("PackageRetrievalClient.ResolveAsync: failed to deserialize PRS response for " + productId + ".", exception_Details2, 163u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
				return (Package: null, HResult: -2147024883);
			}
			if (packageWithDependenciesDto?.Package == null || string.IsNullOrEmpty(packageWithDependenciesDto.Package.Url))
			{
				_eventLogger?.LogWarning("PackageRetrievalClient.ResolveAsync: empty/incomplete response for " + productId + " (no main package).", 169u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
				return (Package: null, HResult: -2147024664);
			}
			if (!Uri.TryCreate(packageWithDependenciesDto.Package.Url, UriKind.Absolute, out var result))
			{
				_eventLogger?.LogError("PackageRetrievalClient.ResolveAsync: main package URL is not an absolute URI for " + productId + " (url=" + UriRedactor.RedactInvalidUriString(packageWithDependenciesDto.Package.Url) + ", fullName=" + (packageWithDependenciesDto.Package.FullName ?? "<null>") + ").", -1, 175u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
				return (Package: null, HResult: -2146697214);
			}
			string scheme = result.Scheme;
			if (!(scheme == "http") && !(scheme == "https"))
			{
				_eventLogger?.LogError("PackageRetrievalClient.ResolveAsync: main package URL scheme must be http or https for " + productId + " (url=" + UriRedactor.RedactQuery(result) + ", fullName=" + (packageWithDependenciesDto.Package.FullName ?? "<null>") + ").", -1, 189u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
				return (Package: null, HResult: -2146697209);
			}
			PackageInfo mainPackage = new PackageInfo(result, packageWithDependenciesDto.Package.SizeInBytes, packageWithDependenciesDto.Package.FullName, IsMainPackage: true);
			List<PackageInfo> list = new List<PackageInfo>();
			if (packageWithDependenciesDto.Dependencies != null)
			{
				int num2 = 0;
				PackageDto[] dependencies = packageWithDependenciesDto.Dependencies;
				foreach (PackageDto packageDto in dependencies)
				{
					Uri result2;
					if (string.IsNullOrEmpty(packageDto?.Url))
					{
						_eventLogger?.LogWarning(string.Format("{0}.ResolveAsync: dependency #{1} for {2} has no URL (fullName={3}); skipped.", "PackageRetrievalClient", num2, productId, packageDto?.FullName ?? "<null>"), 202u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
					}
					else if (!Uri.TryCreate(packageDto.Url, UriKind.Absolute, out result2))
					{
						_eventLogger?.LogWarning(string.Format("{0}.ResolveAsync: dependency #{1} for {2} has a non-absolute URL (url={3}, fullName={4}); skipped.", "PackageRetrievalClient", num2, productId, UriRedactor.RedactInvalidUriString(packageDto.Url), packageDto.FullName ?? "<null>"), 206u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
					}
					else
					{
						scheme = result2.Scheme;
						if (!(scheme == "http") && !(scheme == "https"))
						{
							_eventLogger?.LogWarning(string.Format("{0}.ResolveAsync: dependency #{1} for {2} has an unsupported URL scheme (url={3}, fullName={4}); skipped.", "PackageRetrievalClient", num2, productId, UriRedactor.RedactQuery(result2), packageDto.FullName ?? "<null>"), 211u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
						}
						else
						{
							list.Add(new PackageInfo(result2, packageDto.SizeInBytes, packageDto.FullName));
							_eventLogger?.LogVerbose(string.Format("{0}.ResolveAsync: dependency #{1} for {2} -> host={3}, path={4}, sizeBytes={5} (fullName={6}).", "PackageRetrievalClient", num2, productId, result2.Host, result2.AbsolutePath, packageDto.SizeInBytes, packageDto.FullName ?? "<null>"), 217u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
						}
					}
					num2++;
				}
			}
			_eventLogger?.LogInformation(string.Format("{0}.ResolveAsync: resolved {1} -> main host={2}, path={3}, sizeBytes={4}, fullName={5}, deps={6}.", "PackageRetrievalClient", productId, result.Host, result.AbsolutePath, packageWithDependenciesDto.Package.SizeInBytes, packageWithDependenciesDto.Package.FullName ?? "<null>", list.Count), 224u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveAsync");
			return (Package: new PackageDownloadInfo(mainPackage, list), HResult: 0);
		}

		private string ResolveArchitecture(string productId)
		{
			Architecture oSArchitecture = NativeArchitecture.OSArchitecture;
			if (oSArchitecture == Architecture.Arm)
			{
				_eventLogger?.LogWarning("PackageRetrievalClient.ResolveArchitecture: device architecture is ARM32 for " + productId + "; PRS has no ARM32 token; defaulting to x86.", 254u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveArchitecture");
				return "x86";
			}
			string text = oSArchitecture.ToToken();
			if (text != null)
			{
				return text;
			}
			_eventLogger?.LogWarning(string.Format("{0}.ResolveArchitecture: unsupported device architecture '{1}' for {2}; defaulting to x64.", "PackageRetrievalClient", oSArchitecture, productId), 266u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ResolveArchitecture");
			return "x64";
		}

		private long ParsePlatformVersion(string deviceFamilyVersion, string productId)
		{
			if (long.TryParse(deviceFamilyVersion, out var result))
			{
				return result;
			}
			_eventLogger?.LogWarning("PackageRetrievalClient.ParsePlatformVersion: could not parse DeviceFamilyVersion '" + deviceFamilyVersion + "' for " + productId + "; sending 0.", 281u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalClient.cs", "ParsePlatformVersion");
			return 0L;
		}
	}
	[DataContract]
	internal sealed class PackageDto
	{
		[DataMember(Name = "url")]
		public string Url { get; set; }

		[DataMember(Name = "version")]
		public string Version { get; set; }

		[DataMember(Name = "digest")]
		public string Digest { get; set; }

		[DataMember(Name = "sizeInBytes")]
		public long SizeInBytes { get; set; }

		[DataMember(Name = "fullName")]
		public string FullName { get; set; }
	}
	[DataContract]
	internal sealed class PackageWithDependenciesDto
	{
		[DataMember(Name = "productId")]
		public string ProductId { get; set; }

		[DataMember(Name = "package")]
		public PackageDto Package { get; set; }

		[DataMember(Name = "dependencies")]
		public PackageDto[] Dependencies { get; set; }
	}
	internal class PackageRetrievalInstaller : IInstaller
	{
		private const string LogTag = "PackageRetrievalInstaller";

		private readonly StoreEventLogger _eventLogger;

		private readonly StoreAsimovLogger _asimovLogger;

		private readonly ILinkedEventLogger _linkedEventLogger;

		private readonly IPackageRetrievalClient _packageRetrievalClient;

		private readonly IPackageDownloader _downloader;

		private readonly IPackageManagerDeployer _deployer;

		private CancellationTokenSource _cts = new CancellationTokenSource();

		private InstallState _state = InstallState.Unknown;

		private double _percentComplete;

		private long _totalBytes;

		private Task _installTask = Task.CompletedTask;

		private const int E_FAIL = -2147467259;

		private const int ErrorCancelled = -2147023673;

		public event EventHandler<InstallStatusUpdateEventArgs> InstallStatusUpdate;

		public PackageRetrievalInstaller(StoreEventLogger eventLogger, StoreAsimovLogger asimovLogger, ILinkedEventLogger linkedEventLogger)
			: this(eventLogger, asimovLogger, linkedEventLogger, new PackageRetrievalClient(eventLogger), new PackageDownloader(eventLogger), new PackageManagerDeployer(eventLogger))
		{
		}

		internal PackageRetrievalInstaller(StoreEventLogger eventLogger, StoreAsimovLogger asimovLogger, ILinkedEventLogger linkedEventLogger, IPackageRetrievalClient packageRetrievalClient, IPackageDownloader downloader, IPackageManagerDeployer deployer)
		{
			_eventLogger = eventLogger;
			_asimovLogger = asimovLogger;
			_linkedEventLogger = linkedEventLogger;
			_packageRetrievalClient = packageRetrievalClient ?? throw new ArgumentNullException("packageRetrievalClient");
			_downloader = downloader ?? throw new ArgumentNullException("downloader");
			_deployer = deployer ?? throw new ArgumentNullException("deployer");
		}

		public Task<bool> CheckForLicenseAsync(string productId)
		{
			_eventLogger?.LogVerbose("PackageRetrievalInstaller.CheckForLicenseAsync: no license gate for PRS install of " + productId + "; returning true.", 87u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "CheckForLicenseAsync");
			return Task.FromResult(result: true);
		}

		public Task<bool> GetProductEntitlementAsync(string productId, string campaignId)
		{
			_eventLogger?.LogVerbose("PackageRetrievalInstaller.GetProductEntitlementAsync: no entitlement required for PRS install of " + productId + "; returning true.", 93u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "GetProductEntitlementAsync");
			return Task.FromResult(result: true);
		}

		public Task<bool> IsProductInstalled(string productId, string packageFamilyName)
		{
			return Task.FromResult(_deployer.IsPackageInstalled(productId, packageFamilyName));
		}

		public Task<bool> CheckForUpdatesAsync(string productId)
		{
			_eventLogger?.LogVerbose("PackageRetrievalInstaller.CheckForUpdatesAsync: PRS installer has no update workflow for " + productId + "; returning false.", 106u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "CheckForUpdatesAsync");
			return Task.FromResult(result: false);
		}

		public Task<InstallStatus> ResumeExistingInstallAsync(string productId)
		{
			_eventLogger?.LogVerbose("PackageRetrievalInstaller.ResumeExistingInstallAsync: PRS installer has no resumable install for " + productId + "; returning null.", 112u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "ResumeExistingInstallAsync");
			return Task.FromResult<InstallStatus>(null);
		}

		public Task<InstallStatus> BeginInstallAsync(string productId, string packageFamilyName, string campaignId, string architecture)
		{
			return BeginInstallAsync(productId, packageFamilyName, campaignId, architecture, null);
		}

		public Task<InstallStatus> BeginInstallAsync(string productId, string packageFamilyName, string campaignId, string architecture, Exception originalWuError)
		{
			_eventLogger?.LogInformation("PackageRetrievalInstaller.BeginInstallAsync: starting install for " + productId + " (pfn=" + packageFamilyName + ").", 122u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "BeginInstallAsync");
			_cts?.Dispose();
			_cts = new CancellationTokenSource();
			_percentComplete = 0.0;
			_totalBytes = 0L;
			string pfn = packageFamilyName ?? string.Empty;
			StoreAgentTelemetryContext telemetry = new StoreAgentTelemetryContext(_eventLogger, productId);
			telemetry.TraceInstallRequestReceived();
			telemetry.TraceInstallOperationRequest("0010", "StoreId:" + productId);
			_state = InstallState.Starting;
			_installTask = Task.Run(() => RunInstallSequenceAsync(productId, pfn, telemetry, originalWuError));
			return Task.FromResult(new InstallStatus(productId, InstallState.Starting));
		}

		private async Task RunInstallSequenceAsync(string productId, string packageFamilyName, StoreAgentTelemetryContext telemetry, Exception originalWuError)
		{
			Stopwatch stopwatch = Stopwatch.StartNew();
			InstallState stateBeforeTerminal = _state;
			SecureStagingDirectory staging = null;
			DownloadSet downloaded = default;
			Exception installError = null;
			try
			{
				telemetry?.UpdatePFN(packageFamilyName);
				telemetry?.TraceFulfillmentInitiate(packageFamilyName);
				_eventLogger?.LogInformation("PackageRetrievalInstaller.RunInstallSequenceAsync: resolving package for " + productId + " from PRS.", 191u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
				telemetry?.TraceBeginSearchUpdatePackages();
				var (packageDownloadInfo, num) = await _packageRetrievalClient.ResolveAsync(productId, _cts.Token).ConfigureAwait(continueOnCapturedContext: false);
				if (!packageDownloadInfo.HasValue)
				{
					int num2 = ((num != 0) ? num : (-2147467259));
					_eventLogger?.LogError(string.Format("{0}.RunInstallSequenceAsync: PRS returned no usable package for {1} (hr=0x{2:X8}); aborting install.", "PackageRetrievalInstaller", productId, num2), -1, 201u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
					ReportFailure(new COMException("PRS returned no usable package.", num2));
					return;
				}
				PackageDownloadInfo value = packageDownloadInfo.Value;
				PackageInfo mainPackage = value.MainPackage;
				IReadOnlyList<PackageInfo> dependencies = value.Dependencies;
				telemetry?.UpdateAggregatedPackageFullNames(mainPackage.FullName);
				_eventLogger?.LogInformation(string.Format("{0}.RunInstallSequenceAsync: resolved {1} from PRS (mainHost={2}, mainBytes={3}, deps={4}).", "PackageRetrievalInstaller", productId, mainPackage.Uri.Host, mainPackage.SizeInBytes, dependencies.Count), 215u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
				List<PackageInfo> list = new List<PackageInfo>(dependencies.Count);
				List<long> list2 = new List<long>(dependencies.Count + 1);
				List<string> list3 = new List<string>(dependencies.Count + 1);
				_totalBytes = 0L;
				foreach (PackageInfo item in dependencies)
				{
					if (_deployer.IsDependencySatisfied(productId, item.FullName))
					{
						_eventLogger?.LogInformation(string.Format("{0}.RunInstallSequenceAsync: dependency already satisfied for {1} (pkg={2}, sizeBytes={3}); excluding from download + install.", "PackageRetrievalInstaller", productId, item.FullName, item.SizeInBytes), 231u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
					}
					else
					{
						list.Add(item);
						list2.Add(item.SizeInBytes);
						list3.Add(item.FullName);
						_totalBytes += item.SizeInBytes;
					}
				}
				int count = list.Count;
				list2.Add(mainPackage.SizeInBytes);
				list3.Add(mainPackage.FullName);
				_totalBytes += mainPackage.SizeInBytes;
				telemetry?.UpdateAggregatedPackageFullNames(string.Join(";", list3));
				telemetry?.UpdateDownloadSize((ulong)_totalBytes);
				_eventLogger?.LogInformation(string.Format("{0}.RunInstallSequenceAsync: {1} of {2} dependencies need download+install for {3} (the rest are already satisfied); download size = {4} bytes (deps + main).", "PackageRetrievalInstaller", count, dependencies.Count, productId, _totalBytes), 251u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
				staging = SecureStagingDirectory.Create(IsProcessElevated(), _eventLogger);
				_state = InstallState.Downloading;
				stateBeforeTerminal = _state;
				RaiseStatus(productId);
				telemetry?.TraceEndSearchUpdatePackages();
				telemetry?.TraceBeginDownload();
				InstallProgressAggregator downloadAggregator = new InstallProgressAggregator(list2, (double overall) =>
				{
					_percentComplete = overall;
					RaiseStatus(productId);
				}, productId, _eventLogger, list3);
				try
				{
					downloaded = await _downloader.DownloadAllAsync(mainPackage, list, staging.Path, _cts.Token, (int slot, double percentage) =>
					{
						double num5 = downloadAggregator.Report(slot, percentage);
						ulong currentBytes = ((_totalBytes > 0) ? ((ulong)(num5 / 100.0 * (double)_totalBytes)) : 0);
						telemetry?.TraceDownloadProgressHeartbeat((uint)num5, currentBytes, (ulong)_totalBytes);
					}).ConfigureAwait(continueOnCapturedContext: false);
				}
				catch (OperationCanceledException)
				{
					throw;
				}
				catch (Exception ex2)
				{
					int num3 = ((ex2.HResult != 0) ? ex2.HResult : (-2147467259));
					_eventLogger?.LogException(string.Format("{0}.RunInstallSequenceAsync: main package download failed for {1} (hr=0x{2:X8}); aborting install.", "PackageRetrievalInstaller", productId, num3), ex2, 302u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
					ReportFailure(ex2);
					return;
				}
				telemetry?.TraceEndDownload(_totalBytes, 0);
				_percentComplete = 100.0;
				_state = InstallState.Installing;
				stateBeforeTerminal = _state;
				RaiseStatus(productId);
				List<DownloadedPackage> toInstall = new List<DownloadedPackage>(downloaded.Frameworks.Count + 1);
				toInstall.AddRange(downloaded.Frameworks);
				toInstall.Add(downloaded.Main);
				telemetry?.TraceBeginInstall();
				int mainDeployHr = 0;
				for (int index = 0; index < toInstall.Count; index++)
				{
					DownloadedPackage downloadedPackage = toInstall[index];
					bool isDependency = !downloadedPackage.Package.IsMainPackage;
					_cts.Token.ThrowIfCancellationRequested();
					_eventLogger?.LogInformation(string.Format("{0}.RunInstallSequenceAsync: installing {1} for {2} (pkg={3}, sizeBytes={4}).", "PackageRetrievalInstaller", downloadedPackage.Package.IsMainPackage ? "main package" : $"dependency {index + 1} of {downloaded.Frameworks.Count}", productId, downloadedPackage.Package.FullName, downloadedPackage.Package.SizeInBytes), 336u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
					int num4 = await _deployer.DeployLocalFileAsync(downloadedPackage.LocalPath, productId, downloadedPackage.Package.FullName, isDependency, _cts.Token).ConfigureAwait(continueOnCapturedContext: false);
					if (!isDependency)
					{
						if (num4 == 0)
						{
							_state = InstallState.Completed;
							_percentComplete = 100.0;
							RaiseStatus(productId);
							_eventLogger?.LogInformation("PackageRetrievalInstaller.RunInstallSequenceAsync: install completed successfully for " + productId + ".", 360u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
						}
						else
						{
							_state = InstallState.Error;
							mainDeployHr = num4;
							_eventLogger?.LogError(string.Format("{0}.RunInstallSequenceAsync: main package install failed for {1} (hr=0x{2:X8}).", "PackageRetrievalInstaller", productId, num4), -1, 366u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
						}
					}
				}
				if (_state == InstallState.Completed)
				{
					telemetry?.TraceEndInstall(0);
					telemetry?.TraceFulfillmentComplete(0, (ulong)_totalBytes);
				}
				else
				{
					ReportFailure(new COMException("Main package install failed.", mainDeployHr));
				}
			}
			catch (OperationCanceledException)
			{
				_state = InstallState.Canceled;
				_eventLogger?.LogInformation("PackageRetrievalInstaller.RunInstallSequenceAsync: install canceled for " + productId + ".", 385u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
				telemetry?.TraceCancelInstallation((int)stateBeforeTerminal, -2147023673);
				telemetry?.TraceFulfillmentComplete(-2147023673, (ulong)_totalBytes);
			}
			catch (Exception ex4)
			{
				_eventLogger?.LogException("PackageRetrievalInstaller.RunInstallSequenceAsync: install sequence failed for " + productId + ".", ex4, 393u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
				ReportFailure(ex4);
			}
			finally
			{
				stopwatch.Stop();
				_eventLogger?.LogInformation(string.Format("{0}.RunInstallSequenceAsync: install sequence for {1} finished in {2} ms ", "PackageRetrievalInstaller", productId, stopwatch.ElapsedMilliseconds) + $"(finalState={_state}, percent={_percentComplete:F1}).", 400u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
				RaiseStatus(productId, installError);
				downloaded.Dispose();
				staging?.Dispose();
			}
			void ReportFailure(Exception error)
			{
				_state = InstallState.Error;
				if (originalWuError != null && originalWuError.HResult < 0)
				{
					installError = originalWuError;
				}
				else
				{
					installError = ((error != null && error.HResult < 0) ? error : new COMException("Package Retrieval Service install failed.", -2147467259));
				}
				if (installError == originalWuError)
				{
					_eventLogger?.LogWarning(string.Format("{0}.RunInstallSequenceAsync: PRS fallback failed for {1} (prsHr=0x{2:X8}); reporting original WU failure (hr=0x{3:X8}).", "PackageRetrievalInstaller", productId, error.HResult, installError.HResult), 168u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "RunInstallSequenceAsync");
				}
				telemetry?.TraceEndOpenStageAsFailure(installError.HResult);
				telemetry?.TraceFulfillmentComplete(installError.HResult, (ulong)_totalBytes);
			}
		}

		private static bool IsProcessElevated()
		{
			using WindowsIdentity ntIdentity = WindowsIdentity.GetCurrent();
			return new WindowsPrincipal(ntIdentity).IsInRole(WindowsBuiltInRole.Administrator);
		}

		public void CancelInstall(string productId)
		{
			_eventLogger?.LogInformation("PackageRetrievalInstaller.CancelInstall: cancel requested for " + productId + ".", 425u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "CancelInstall");
			try
			{
				_cts.Cancel();
			}
			catch (Exception exception_Details)
			{
				_eventLogger?.LogException("PackageRetrievalInstaller.CancelInstall: cancel failed for " + productId + ".", exception_Details, 432u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\PackageRetrievalInstaller.cs", "CancelInstall");
			}
		}

		public Task WaitForCompletionAsync()
		{
			return _installTask;
		}

		public Task<InstallState> GetInstallStateAsync(string productId)
		{
			return Task.FromResult(_state);
		}

		private void RaiseStatus(string productId, Exception errorCode = null)
		{
			InstallStatus installStatus = new InstallStatus(productId, _state)
			{
				PercentComplete = _percentComplete,
				ErrorCode = errorCode
			};
			if (_totalBytes > 0)
			{
				installStatus.DownloadSizeInBytes = (ulong)_totalBytes;
				installStatus.BytesDownloaded = (ulong)(_percentComplete / 100.0 * (double)_totalBytes);
			}
			InstallStatusUpdate?.Invoke(this, new InstallStatusUpdateEventArgs(installStatus));
		}
	}
	internal sealed class SecureStagingDirectory : IDisposable
	{
		private const string LogTag = "SecureStagingDirectory";

		private readonly StoreEventLogger _eventLogger;

		private readonly bool _elevated;

		private readonly SecurityIdentifier _systemSid = new SecurityIdentifier(WellKnownSidType.LocalSystemSid, null);

		private readonly SecurityIdentifier _adminsSid = new SecurityIdentifier(WellKnownSidType.BuiltinAdministratorsSid, null);

		private readonly SecurityIdentifier _currentUserSid;

		public string Path { get; }

		private SecureStagingDirectory(string path, bool elevated, SecurityIdentifier currentUserSid, StoreEventLogger eventLogger)
		{
			Path = path;
			_elevated = elevated;
			_currentUserSid = currentUserSid;
			_eventLogger = eventLogger;
		}

		public static SecureStagingDirectory Create(bool elevated, StoreEventLogger eventLogger)
		{
			SecurityIdentifier user;
			using (WindowsIdentity windowsIdentity = WindowsIdentity.GetCurrent())
			{
				user = windowsIdentity.User;
			}
			string text = (elevated ? System.IO.Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.CommonApplicationData), "StoreInstaller", "stage") : System.IO.Path.Combine(System.IO.Path.GetTempPath(), "StoreInstaller", "stage"));
			SecureStagingDirectory secureStagingDirectory = new SecureStagingDirectory(System.IO.Path.Combine(text, Guid.NewGuid().ToString("N")), elevated, user, eventLogger);
			secureStagingDirectory.Initialize(text);
			return secureStagingDirectory;
		}

		private void Initialize(string rootBase)
		{
			string directoryName = System.IO.Path.GetDirectoryName(rootBase);
			EnsureSecureDirectory(directoryName);
			EnsureSecureDirectory(rootBase);
			Directory.CreateDirectory(Path, BuildProtectedSecurity());
			VerifyNotReparsePoint(Path);
			_eventLogger?.LogInformation(string.Format("{0}.Create: staging dir ready at {1} (elevated={2}).", "SecureStagingDirectory", Path, _elevated), 111u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\SecureStagingDirectory.cs", "Initialize");
		}

		private void EnsureSecureDirectory(string path)
		{
			if (!Directory.Exists(path))
			{
				Directory.CreateDirectory(path, BuildProtectedSecurity());
			}
			VerifyNotReparsePoint(path);
			VerifyTrustedOwner(path);
			try
			{
				Directory.SetAccessControl(path, BuildProtectedSecurity());
			}
			catch (Exception inner)
			{
				throw new SecurityException("SecureStagingDirectory: could not re-assert protected ACL on staging segment '" + path + "'.", inner);
			}
		}

		private DirectorySecurity BuildProtectedSecurity()
		{
			DirectorySecurity directorySecurity = new DirectorySecurity();
			directorySecurity.SetAccessRuleProtection(isProtected: true, preserveInheritance: false);
			directorySecurity.AddAccessRule(new FileSystemAccessRule(_systemSid, FileSystemRights.FullControl, InheritanceFlags.ContainerInherit | InheritanceFlags.ObjectInherit, PropagationFlags.None, AccessControlType.Allow));
			directorySecurity.AddAccessRule(new FileSystemAccessRule(_adminsSid, FileSystemRights.FullControl, InheritanceFlags.ContainerInherit | InheritanceFlags.ObjectInherit, PropagationFlags.None, AccessControlType.Allow));
			if (_elevated)
			{
				directorySecurity.SetOwner(_adminsSid);
			}
			else
			{
				directorySecurity.AddAccessRule(new FileSystemAccessRule(_currentUserSid, FileSystemRights.FullControl, InheritanceFlags.ContainerInherit | InheritanceFlags.ObjectInherit, PropagationFlags.None, AccessControlType.Allow));
				directorySecurity.SetOwner(_currentUserSid);
			}
			return directorySecurity;
		}

		private void VerifyNotReparsePoint(string path)
		{
			FileAttributes attributes;
			try
			{
				attributes = File.GetAttributes(path);
			}
			catch (Exception inner)
			{
				throw new SecurityException("SecureStagingDirectory: could not read attributes of staging segment '" + path + "'.", inner);
			}
			if ((attributes & FileAttributes.ReparsePoint) != 0)
			{
				throw new SecurityException("SecureStagingDirectory: staging segment '" + path + "' is a reparse point (junction/symlink); refusing to use it (possible redirection attack).");
			}
		}

		private void VerifyTrustedOwner(string path)
		{
			IdentityReference owner;
			try
			{
				owner = Directory.GetAccessControl(path).GetOwner(typeof(SecurityIdentifier));
			}
			catch (Exception inner)
			{
				throw new SecurityException("SecureStagingDirectory: could not read owner of staging segment '" + path + "'.", inner);
			}
			if (!(owner == _systemSid) && !(owner == _adminsSid) && (_elevated || !(owner == _currentUserSid)))
			{
				throw new SecurityException(string.Format("{0}: staging segment '{1}' has untrusted owner '{2}'; refusing to use it (possible pre-creation attack).", "SecureStagingDirectory", path, owner));
			}
		}

		public void Dispose()
		{
			try
			{
				if (Directory.Exists(Path))
				{
					ReparseSafeDelete(Path);
				}
			}
			catch (Exception exception_Details)
			{
				_eventLogger?.LogException("SecureStagingDirectory.Dispose: could not delete staging dir '" + Path + "'.", exception_Details, 233u, "D:\\a\\_work\\1\\s\\src\\StoreInstaller\\Acquisition\\PackageRetrieval\\SecureStagingDirectory.cs", "Dispose");
			}
		}

		private static void ReparseSafeDelete(string dir)
		{
			if ((File.GetAttributes(dir) & FileAttributes.ReparsePoint) != 0)
			{
				Directory.Delete(dir, recursive: false);
				return;
			}
			string[] files = Directory.GetFiles(dir);
			for (int i = 0; i < files.Length; i++)
			{
				File.Delete(files[i]);
			}
			files = Directory.GetDirectories(dir);
			for (int i = 0; i < files.Length; i++)
			{
				ReparseSafeDelete(files[i]);
			}
			Directory.Delete(dir, recursive: false);
		}
	}
}
