using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Messaging;

public enum FunctionDefinitionType
{
	[Display(ShortName = "F0000")]
	InternalServerMessage,
	[Display(ShortName = "F0030")]
	SubmitFeedback,
	[Display(ShortName = "F0100")]
	GetReferenceData,
	[Display(ShortName = "F0101")]
	GetCacheableData,
	[Display(ShortName = "F0300")]
	WorkfileSearch,
	[Display(ShortName = "F0325")]
	WorkfileGetSingle,
	[Display(ShortName = "F0326")]
	WorkfileUpsert,
	[Display(ShortName = "F0330")]
	WorkfileCreate,
	[Display(ShortName = "F0344")]
	WorkfileRelease,
	[Display(ShortName = "F0352")]
	NewOpportunity,
	[Display(ShortName = "F0380")]
	ConvertToRepairOrder,
	[Display(ShortName = "F0390")]
	WorkerTaskUpsert,
	[Display(ShortName = "F0460")]
	GetDuplicateClaim,
	[Display(ShortName = "F0465")]
	UpsertUserClientFeature,
	[Display(ShortName = "F0496")]
	UpdateSopItem,
	[Display(ShortName = "F0497")]
	UpdateSopStaticData,
	[Display(ShortName = "F7597")]
	GetRepairFacilityIsvAppData,
	[Display(ShortName = "F7598")]
	ExportWorkfile,
	[Display(ShortName = "F1310")]
	CreateElectronicPurchaseOrder,
	[Display(ShortName = "F2481")]
	GetWorkfileWithRepairPlans,
	[Display(ShortName = "F2490")]
	UpsertCustomerVisitRepairPlan,
	[Display(ShortName = "F2499")]
	GetProductionSchedule,
	[Display(ShortName = "F2600")]
	GetWorkHoursCalendar,
	[Display(ShortName = "F4100")]
	VinDecode,
	[Display(ShortName = "F4101")]
	MotorChapterSearch,
	[Display(ShortName = "F4110")]
	GetUserMessages,
	[Display(ShortName = "F4140")]
	DeleteUserMessage,
	[Display(ShortName = "F0600")]
	UploadAttachment,
	[Display(ShortName = "F0610")]
	UploadAttachmentThumbnail,
	[Display(ShortName = "F0620")]
	UploadCustomerVisitAttachment,
	[Display(ShortName = "F0700")]
	VehicleOptionGroupGetSingle,
	[Display(ShortName = "F1121")]
	GetRepairFacilityById,
	[Display(ShortName = "F1160")]
	GetAllProfileUpdateTimes,
	[Display(ShortName = "F2140")]
	SearchExistingCustomers,
	[Display(ShortName = "F4000")]
	SearchPartsDashboard,
	[Display(ShortName = "F4400")]
	SearchLaborDashboard,
	[Display(ShortName = "F9210")]
	GetWorker,
	[Display(ShortName = "F9220")]
	UpdateWorker,
	[Display(ShortName = "F9500")]
	SearchVendor,
	[Display(ShortName = "F9505")]
	GetVendors,
	[Display(ShortName = "F9506")]
	GetVendorsByRepairFacility,
	[Display(ShortName = "F5412")]
	CreateVendorQuote,
	[Display(ShortName = "F5420")]
	GetVendorQuotesByWorkfile,
	[Display(ShortName = "F5620")]
	GetDealerManagementRepairOrderLink,
	[Display(ShortName = "F10000")]
	GetNotificationContactsByWorkfileId,
	[Display(ShortName = "F11000")]
	AllocatePromotionCode,
	[Display(ShortName = "F11001")]
	CheckPromotionAllocation
}
