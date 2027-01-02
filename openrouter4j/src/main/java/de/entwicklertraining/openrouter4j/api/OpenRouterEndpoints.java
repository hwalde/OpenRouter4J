package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiClientSettings;
import de.entwicklertraining.api.base.ApiHttpConfiguration;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.model.Json;

/** Entry points of every generated operation. Generated, do not edit. */
public abstract class OpenRouterEndpoints extends ApiClient {

    protected OpenRouterEndpoints(ApiClientSettings settings, ApiHttpConfiguration httpConfig) {
        super(settings, httpConfig);
    }

    /** @return the client the requests are sent with */
    protected abstract OpenRouterClient client();

    /** @return the client for the {@code /api/alpha} namespace */
    protected abstract OpenRouterClient alphaClient();

    /** Get user activity grouped by endpoint. {@code GET /activity} */
    public final GetUserActivityRequest.Builder activity() {
        return GetUserActivityRequest.builder(client());
    }

    /** Submit a Decisions request. {@code POST /api/alpha/decisions} */
    public final CreateApiAlphaDecisionsRequest.Builder alphaDecisions() {
        return CreateApiAlphaDecisionsRequest.builder(alphaClient());
    }

    /** Get available analytics metrics and dimensions. {@code GET /analytics/meta} */
    public final GetAnalyticsMetaRequest.Builder analyticsMeta() {
        return GetAnalyticsMetaRequest.builder(client());
    }

    /** Query analytics data. {@code POST /analytics/query} */
    public final QueryAnalyticsRequest.Builder analyticsQuery() {
        return QueryAnalyticsRequest.builder(client());
    }

    /** List Benchmarks. {@code GET /benchmarks} */
    public final GetBenchmarksRequest.Builder benchmarks() {
        return GetBenchmarksRequest.builder(client());
    }

    /** Create authorization code. {@code POST /auth/keys/code} */
    public final CreateAuthKeysCodeRequest.Builder createAuthorizationCode() {
        return CreateAuthKeysCodeRequest.builder(client());
    }

    /** Get remaining credits. {@code GET /credits} */
    public final GetCreditsRequest.Builder credits() {
        return GetCreditsRequest.builder(client());
    }

    /** Get current API key. {@code GET /key} */
    public final GetCurrentKeyRequest.Builder currentKey() {
        return GetCurrentKeyRequest.builder(client());
    }

    /** Submit a Decisions request. {@code POST /decisions} */
    public final CreateDecisionsRequest.Builder decisions() {
        return CreateDecisionsRequest.builder(client());
    }

    /** Submit an embedding request. {@code POST /embeddings} */
    public final CreateEmbeddingsRequest.Builder embeddings() {
        return CreateEmbeddingsRequest.builder(client());
    }

    /** List all embeddings models. {@code GET /embeddings/models} */
    public final ListEmbeddingsModelsRequest.Builder embeddingsModels() {
        return ListEmbeddingsModelsRequest.builder(client());
    }

    /** Exchange authorization code for API key. {@code POST /auth/keys} */
    public final ExchangeAuthCodeForAPIKeyRequest.Builder exchangeAuthorizationCode() {
        return ExchangeAuthCodeForAPIKeyRequest.builder(client());
    }

    /** Exchange a workload identity token. {@code POST /oauth/token} */
    public final CreateOauthTokenRequest.Builder exchangeWorkloadIdentityToken() {
        return CreateOauthTokenRequest.builder(client());
    }

    /** Submit an Extractions request. {@code POST /api/alpha/extractions} */
    public final CreateApiAlphaExtractionsRequest.Builder extractions() {
        return CreateApiAlphaExtractionsRequest.builder(alphaClient());
    }

    /** Submit product feedback. {@code POST /feedback} */
    public final SubmitProductFeedbackRequest.Builder feedback() {
        return SubmitProductFeedbackRequest.builder(client());
    }

    /** Get request &amp; usage metadata for a generation. {@code GET /generation} */
    public final GetGenerationRequest.Builder generation() {
        return GetGenerationRequest.builder(client());
    }

    /** Get request &amp; usage metadata for a generation. {@code GET /generation} */
    public final GetGenerationRequest.Builder generation(String id) {
        return GetGenerationRequest.builder(client()).id(id);
    }

    /** Get stored prompt, completion, and error content for a generation. {@code GET /generation/content} */
    public final ListGenerationContentRequest.Builder generationContent() {
        return ListGenerationContentRequest.builder(client());
    }

    /** Get stored prompt, completion, and error content for a generation. {@code GET /generation/content} */
    public final ListGenerationContentRequest.Builder generationContent(String id) {
        return ListGenerationContentRequest.builder(client()).id(id);
    }

    /** Submit feedback for a generation. {@code POST /generation/feedback} */
    public final SubmitGenerationFeedbackRequest.Builder generationFeedback() {
        return SubmitGenerationFeedbackRequest.builder(client());
    }

    /** Get a model by its slug. {@code GET /model/{author}/{slug}} */
    public final GetModelRequest.Builder model(String author, String slug) {
        return GetModelRequest.builder(client(), author, slug);
    }

    /** Get a model by its slug. {@code GET /model/{author}/{slug}} */
    public final GetModelRequest.Builder model(String modelId) {
        return GetModelRequest.builder(client(), Json.author(modelId), Json.slug(modelId));
    }

    /** List all endpoints for a model. {@code GET /models/{author}/{slug}/endpoints} */
    public final ListEndpointsRequest.Builder modelEndpoints(String author, String slug) {
        return ListEndpointsRequest.builder(client(), author, slug);
    }

    /** List all endpoints for a model. {@code GET /models/{author}/{slug}/endpoints} */
    public final ListEndpointsRequest.Builder modelEndpoints(String modelId) {
        return ListEndpointsRequest.builder(client(), Json.author(modelId), Json.slug(modelId));
    }

    /** List all models and their properties. {@code GET /models} */
    public final GetModelsRequest.Builder models() {
        return GetModelsRequest.builder(client());
    }

    /** Get total count of available models. {@code GET /models/count} */
    public final ListModelsCountRequest.Builder modelsCount() {
        return ListModelsCountRequest.builder(client());
    }

    /** OpenRouter access token signing keys. {@code GET /oauth/jwks} */
    public final ListOauthJwksRequest.Builder oauthJwks() {
        return ListOauthJwksRequest.builder(client());
    }

    /** List all providers. {@code GET /providers} */
    public final ListProvidersRequest.Builder providers() {
        return ListProvidersRequest.builder(client());
    }

    /** Submit a rerank request. {@code POST /rerank} */
    public final CreateRerankRequest.Builder rerank() {
        return CreateRerankRequest.builder(client());
    }

    /** List all rerank models. {@code GET /rerank/models} */
    public final ListRerankModelsRequest.Builder rerankModels() {
        return ListRerankModelsRequest.builder(client());
    }

    /** Submit a System One request. {@code POST /systemone} */
    public final CreateSystemoneRequest.Builder systemOne() {
        return CreateSystemoneRequest.builder(client());
    }

    /** Task classification market share. {@code GET /classifications/task} */
    public final GetTaskClassificationsRequest.Builder taskClassifications() {
        return GetTaskClassificationsRequest.builder(client());
    }

    /** List models filtered by user provider preferences, privacy settings, and guardrails. {@code GET /models/user} */
    public final ListModelsUserRequest.Builder userModels() {
        return ListModelsUserRequest.builder(client());
    }

    /** Preview the impact of ZDR on the available endpoints. {@code GET /endpoints/zdr} */
    public final ListEndpointsZdrRequest.Builder zdrEndpoints() {
        return ListEndpointsZdrRequest.builder(client());
    }

    /** @return the {@code apiKeyTags} operations */
    public final ApiKeyTagsEndpoints apiKeyTags() {
        return new ApiKeyTagsEndpoints();
    }

    /** The {@code apiKeyTags} operations. */
    public final class ApiKeyTagsEndpoints {
        private ApiKeyTagsEndpoints() {
        }

        /** Define an API key tag key. {@code POST /api-key-tags} */
        public final CreateApiKeyTagRequest.Builder create() {
            return CreateApiKeyTagRequest.builder(client());
        }

        /** Delete an API key tag key. {@code DELETE /api-key-tags/{key}} */
        public final DeleteApiKeyTagRequest.Builder delete(String key) {
            return DeleteApiKeyTagRequest.builder(client(), key);
        }

        /** Get an API key tag key. {@code GET /api-key-tags/{key}} */
        public final GetApiKeyTagRequest.Builder get(String key) {
            return GetApiKeyTagRequest.builder(client(), key);
        }

        /** List API key tag keys. {@code GET /api-key-tags} */
        public final ListApiKeyTagsRequest.Builder list() {
            return ListApiKeyTagsRequest.builder(client());
        }

        /** Update an API key tag key. {@code PATCH /api-key-tags/{key}} */
        public final UpdateApiKeyTagRequest.Builder update(String key) {
            return UpdateApiKeyTagRequest.builder(client(), key);
        }
    }

    /** @return the {@code audio} operations */
    public final AudioEndpoints audio() {
        return new AudioEndpoints();
    }

    /** The {@code audio} operations. */
    public final class AudioEndpoints {
        private AudioEndpoints() {
        }

        /** Create a speech generation job. {@code POST /audio/speech/jobs} */
        public final CreateAudioSpeechJobsRequest.Builder createSpeechJob() {
            return CreateAudioSpeechJobsRequest.builder(client());
        }

        /** Create speech. {@code POST /audio/speech} */
        public final CreateAudioSpeechRequest.Builder speech() {
            return CreateAudioSpeechRequest.builder(client());
        }

        /** Poll a speech generation job. {@code GET /audio/speech/jobs/{jobId}} */
        public final ListAudioSpeechJobsRequest.Builder speechJob(String jobId) {
            return ListAudioSpeechJobsRequest.builder(client(), jobId);
        }

        /** Get a text-to-speech model. {@code GET /audio/speech/models/{author}/{slug}} */
        public final GetSpeechModelRequest.Builder speechModel(String author, String slug) {
            return GetSpeechModelRequest.builder(client(), author, slug);
        }

        /** Get a text-to-speech model. {@code GET /audio/speech/models/{author}/{slug}} */
        public final GetSpeechModelRequest.Builder speechModel(String modelId) {
            return GetSpeechModelRequest.builder(client(), Json.author(modelId), Json.slug(modelId));
        }

        /** List text-to-speech models. {@code GET /audio/speech/models} */
        public final ListSpeechModelsRequest.Builder speechModels() {
            return ListSpeechModelsRequest.builder(client());
        }

        /** Get a speech-to-text model. {@code GET /audio/transcriptions/models/{author}/{slug}} */
        public final GetTranscriptionModelRequest.Builder transcriptionModel(String author, String slug) {
            return GetTranscriptionModelRequest.builder(client(), author, slug);
        }

        /** Get a speech-to-text model. {@code GET /audio/transcriptions/models/{author}/{slug}} */
        public final GetTranscriptionModelRequest.Builder transcriptionModel(String modelId) {
            return GetTranscriptionModelRequest.builder(client(), Json.author(modelId), Json.slug(modelId));
        }

        /** List speech-to-text models. {@code GET /audio/transcriptions/models} */
        public final ListTranscriptionModelsRequest.Builder transcriptionModels() {
            return ListTranscriptionModelsRequest.builder(client());
        }

        /** Create transcription. {@code POST /audio/transcriptions} */
        public final CreateAudioTranscriptionsRequest.Builder transcriptions() {
            return CreateAudioTranscriptionsRequest.builder(client());
        }
    }

    /** @return the {@code batches} operations */
    public final BatchesEndpoints batches() {
        return new BatchesEndpoints();
    }

    /** The {@code batches} operations. */
    public final class BatchesEndpoints {
        private BatchesEndpoints() {
        }

        /** Cancel a batch. {@code POST /batches/{id}/cancel} */
        public final CancelBatchRequest.Builder cancel(String id) {
            return CancelBatchRequest.builder(client(), id);
        }

        /** Delete a batch. {@code DELETE /batches/{id}} */
        public final DeleteBatchRequest.Builder delete(String id) {
            return DeleteBatchRequest.builder(client(), id);
        }

        /** Get a batch. {@code GET /batches/{id}} */
        public final GetBatchesRequest.Builder get(String id) {
            return GetBatchesRequest.builder(client(), id);
        }

        /** List batches. {@code GET /batches} */
        public final ListBatchesRequest.Builder list() {
            return ListBatchesRequest.builder(client());
        }

        /** Get batch results. {@code GET /batches/{id}/results} */
        public final GetBatchResultsRequest.Builder results(String id) {
            return GetBatchResultsRequest.builder(client(), id);
        }

        /** Create a batch. {@code POST /batches} */
        public final CreateBatchesRequest.Builder submit() {
            return CreateBatchesRequest.builder(client());
        }
    }

    /** @return the {@code byok} operations */
    public final ByokEndpoints byok() {
        return new ByokEndpoints();
    }

    /** The {@code byok} operations. */
    public final class ByokEndpoints {
        private ByokEndpoints() {
        }

        /** Create a BYOK provider credential. {@code POST /byok} */
        public final CreateBYOKKeyRequest.Builder create() {
            return CreateBYOKKeyRequest.builder(client());
        }

        /** Delete a BYOK provider credential. {@code DELETE /byok/{id}} */
        public final DeleteBYOKKeyRequest.Builder delete(String id) {
            return DeleteBYOKKeyRequest.builder(client(), id);
        }

        /** Get a BYOK provider credential. {@code GET /byok/{id}} */
        public final GetBYOKKeyRequest.Builder get(String id) {
            return GetBYOKKeyRequest.builder(client(), id);
        }

        /** List BYOK provider credentials. {@code GET /byok} */
        public final ListBYOKKeysRequest.Builder list() {
            return ListBYOKKeysRequest.builder(client());
        }

        /** Update a BYOK provider credential. {@code PATCH /byok/{id}} */
        public final UpdateBYOKKeyRequest.Builder update(String id) {
            return UpdateBYOKKeyRequest.builder(client(), id);
        }
    }

    /** @return the {@code completions} operations */
    public final CompletionsEndpoints completions() {
        return new CompletionsEndpoints();
    }

    /** The {@code completions} operations. */
    public final class CompletionsEndpoints {
        private CompletionsEndpoints() {
        }

        /** Create a text completion (legacy Completions API). {@code POST /completions} */
        public final CreateCompletionRequest.Builder create() {
            return CreateCompletionRequest.builder(client());
        }
    }

    /** @return the {@code containers} operations */
    public final ContainersEndpoints containers() {
        return new ContainersEndpoints();
    }

    /** The {@code containers} operations. */
    public final class ContainersEndpoints {
        private ContainersEndpoints() {
        }

        /** Retrieve a container file. {@code GET /containers/{container_id}/files/{file_id}} */
        public final GetContainerFileRequest.Builder file(String containerId, String fileId) {
            return GetContainerFileRequest.builder(client(), containerId, fileId);
        }

        /** Download container file content. {@code GET /containers/{container_id}/files/{file_id}/content} */
        public final DownloadContainerFileContentRequest.Builder fileContent(String containerId, String fileId) {
            return DownloadContainerFileContentRequest.builder(client(), containerId, fileId);
        }

        /** List container files. {@code GET /containers/{container_id}/files} */
        public final ListContainerFilesRequest.Builder listFiles(String containerId) {
            return ListContainerFilesRequest.builder(client(), containerId);
        }

        /** Promote a container file into workspace documents. {@code POST /containers/{container_id}/files/{file_id}/promote} */
        public final PromoteContainerFileRequest.Builder promoteFile(String containerId, String fileId) {
            return PromoteContainerFileRequest.builder(client(), containerId, fileId);
        }
    }

    /** @return the {@code creditPurchases} operations */
    public final CreditPurchasesEndpoints creditPurchases() {
        return new CreditPurchasesEndpoints();
    }

    /** The {@code creditPurchases} operations. */
    public final class CreditPurchasesEndpoints {
        private CreditPurchasesEndpoints() {
        }

        /** Buy credits with a machine payment. {@code POST /credits/purchases} */
        public final CreateCreditsPurchasesRequest.Builder buy() {
            return CreateCreditsPurchasesRequest.builder(client());
        }

        /** Deprecated Coinbase Commerce charge endpoint. {@code POST /credits/coinbase}
     * @deprecated Deprecated. The Coinbase APIs used by this endpoint have been deprecated, so Coinbase Commerce charges have been removed. Use the web credits purchase flow instead. */
        @Deprecated
        public final CreateCoinbaseChargeRequest.Builder coinbaseCharge() {
            return CreateCoinbaseChargeRequest.builder(client());
        }

        /** Get a credit purchase. {@code GET /credits/purchases/{id}} */
        public final ListCreditsPurchasesRequest.Builder get(String id) {
            return ListCreditsPurchasesRequest.builder(client(), id);
        }

        /** Agent setup guide, served at the purchases collection. {@code GET /credits/purchases} */
        public final GetCreditPurchasesSetupGuideRequest.Builder guide() {
            return GetCreditPurchasesSetupGuideRequest.builder(client());
        }

        /** Agent setup guide for buying credits with a machine payment. {@code GET /credits/purchases/setup} */
        public final ListCreditsPurchasesSetupRequest.Builder setup() {
            return ListCreditsPurchasesSetupRequest.builder(client());
        }

        /** Agent skill for buying OpenRouter credits. {@code GET /credits/purchases/SKILL.md} */
        public final ListCreditsPurchasesSKILLMdRequest.Builder skill() {
            return ListCreditsPurchasesSKILLMdRequest.builder(client());
        }
    }

    /** @return the {@code datasets} operations */
    public final DatasetsEndpoints datasets() {
        return new DatasetsEndpoints();
    }

    /** The {@code datasets} operations. */
    public final class DatasetsEndpoints {
        private DatasetsEndpoints() {
        }

        /** Top apps by token usage. {@code GET /datasets/app-rankings} */
        public final GetAppRankingsRequest.Builder appRankings() {
            return GetAppRankingsRequest.builder(client());
        }

        /** Daily token totals for top 50 models. {@code GET /datasets/rankings-daily} */
        public final GetRankingsDailyRequest.Builder rankingsDaily() {
            return GetRankingsDailyRequest.builder(client());
        }

        /** Cost per session by harness and model. {@code GET /datasets/session-cost} */
        public final GetSessionCostRequest.Builder sessionCost() {
            return GetSessionCostRequest.builder(client());
        }
    }

    /** @return the {@code externalUsers} operations */
    public final ExternalUsersEndpoints externalUsers() {
        return new ExternalUsersEndpoints();
    }

    /** The {@code externalUsers} operations. */
    public final class ExternalUsersEndpoints {
        private ExternalUsersEndpoints() {
        }

        /** Deactivate a registered external user. {@code DELETE /external-users/{user}} */
        public final DeleteExternalUserRequest.Builder deactivate(String user) {
            return DeleteExternalUserRequest.builder(client(), user);
        }

        /** Get a registered external user. {@code GET /external-users/{user}} */
        public final GetExternalUserRequest.Builder get(String user) {
            return GetExternalUserRequest.builder(client(), user);
        }

        /** List registered external users. {@code GET /external-users} */
        public final ListExternalUsersRequest.Builder list() {
            return ListExternalUsersRequest.builder(client());
        }

        /** Register an external user. {@code POST /external-users} */
        public final CreateExternalUserRequest.Builder register() {
            return CreateExternalUserRequest.builder(client());
        }

        /** Update a registered external user. {@code PATCH /external-users/{user}} */
        public final UpdateExternalUserRequest.Builder update(String user) {
            return UpdateExternalUserRequest.builder(client(), user);
        }
    }

    /** @return the {@code files} operations */
    public final FilesEndpoints files() {
        return new FilesEndpoints();
    }

    /** The {@code files} operations. */
    public final class FilesEndpoints {
        private FilesEndpoints() {
        }

        /** Download file content. {@code GET /files/{file_id}/content} */
        public final DownloadFileContentRequest.Builder content(String fileId) {
            return DownloadFileContentRequest.builder(client(), fileId);
        }

        /** Delete a file. {@code DELETE /files/{file_id}} */
        public final DeleteFileRequest.Builder delete(String fileId) {
            return DeleteFileRequest.builder(client(), fileId);
        }

        /** Get file metadata. {@code GET /files/{file_id}} */
        public final GetFileMetadataRequest.Builder get(String fileId) {
            return GetFileMetadataRequest.builder(client(), fileId);
        }

        /** List files. {@code GET /files} */
        public final ListFilesRequest.Builder list() {
            return ListFilesRequest.builder(client());
        }

        /** Upload a file. {@code POST /files} */
        public final UploadFileRequest.Builder upload() {
            return UploadFileRequest.builder(client());
        }

        /** Get storage usage. {@code GET /files/usage} */
        public final GetFilesUsageRequest.Builder usage() {
            return GetFilesUsageRequest.builder(client());
        }
    }

    /** @return the {@code guardrailPolicies} operations */
    public final GuardrailPoliciesEndpoints guardrailPolicies() {
        return new GuardrailPoliciesEndpoints();
    }

    /** The {@code guardrailPolicies} operations. */
    public final class GuardrailPoliciesEndpoints {
        private GuardrailPoliciesEndpoints() {
        }

        /** Get an API key policy assignment. {@code GET /guardrails/policies/assignments/api-keys/{hash}} */
        public final GetApiKeyPolicyAssignmentRequest.Builder apiKeyPolicyAssignment(String hash) {
            return GetApiKeyPolicyAssignmentRequest.builder(client(), hash);
        }

        /** Change an API key policy assignment. {@code PUT /guardrails/policies/assignments/api-keys/{hash}} */
        public final ChangeApiKeyPolicyAssignmentRequest.Builder changeApiKeyPolicyAssignment(String hash) {
            return ChangeApiKeyPolicyAssignmentRequest.builder(client(), hash);
        }

        /** Change a member policy assignment. {@code PUT /guardrails/policies/assignments/members/{member_id}} */
        public final ChangeMemberPolicyAssignmentRequest.Builder changeMemberPolicyAssignment(String memberId) {
            return ChangeMemberPolicyAssignmentRequest.builder(client(), memberId);
        }

        /** Create a workspace-wide policy. {@code POST /guardrails/policies/account} */
        public final CreateAccountPolicyRequest.Builder createAccountPolicy() {
            return CreateAccountPolicyRequest.builder(client());
        }

        /** Create a budget policy. {@code POST /guardrails/policies/budget} */
        public final CreateBudgetPolicyRequest.Builder createBudgetPolicy() {
            return CreateBudgetPolicyRequest.builder(client());
        }

        /** Create a capacity policy. {@code POST /guardrails/policies/capacity} */
        public final CreateCapacityPolicyRequest.Builder createCapacityPolicy() {
            return CreateCapacityPolicyRequest.builder(client());
        }

        /** Create a model availability policy. {@code POST /guardrails/policies/model-availability} */
        public final CreateModelAvailabilityPolicyRequest.Builder createModelAvailabilityPolicy() {
            return CreateModelAvailabilityPolicyRequest.builder(client());
        }

        /** Create a moderation policy. {@code POST /guardrails/policies/moderation} */
        public final CreateModerationPolicyRequest.Builder createModerationPolicy() {
            return CreateModerationPolicyRequest.builder(client());
        }

        /** Delete a workspace-wide policy. {@code DELETE /guardrails/policies/account/{id}} */
        public final DeleteAccountPolicyRequest.Builder deleteAccountPolicy(String id) {
            return DeleteAccountPolicyRequest.builder(client(), id);
        }

        /** Delete a budget policy. {@code DELETE /guardrails/policies/budget/{id}} */
        public final DeleteBudgetPolicyRequest.Builder deleteBudgetPolicy(String id) {
            return DeleteBudgetPolicyRequest.builder(client(), id);
        }

        /** Delete a capacity policy. {@code DELETE /guardrails/policies/capacity/{id}} */
        public final DeleteCapacityPolicyRequest.Builder deleteCapacityPolicy(String id) {
            return DeleteCapacityPolicyRequest.builder(client(), id);
        }

        /** Delete a model availability policy. {@code DELETE /guardrails/policies/model-availability/{id}} */
        public final DeleteModelAvailabilityPolicyRequest.Builder deleteModelAvailabilityPolicy(String id) {
            return DeleteModelAvailabilityPolicyRequest.builder(client(), id);
        }

        /** Delete a moderation policy. {@code DELETE /guardrails/policies/moderation/{id}} */
        public final DeleteModerationPolicyRequest.Builder deleteModerationPolicy(String id) {
            return DeleteModerationPolicyRequest.builder(client(), id);
        }

        /** Restore a member to a SCIM group policy. {@code DELETE /guardrails/policies/assignments/scim-groups/{mapping_id}/opt-outs} */
        public final DeleteScimGroupPolicyOptOutRequest.Builder deleteScimGroupPolicyOptOut(String mappingId) {
            return DeleteScimGroupPolicyOptOutRequest.builder(client(), mappingId);
        }

        /** Get a budget policy. {@code GET /guardrails/policies/budget/{id}} */
        public final GetBudgetPolicyRequest.Builder getBudgetPolicy(String id) {
            return GetBudgetPolicyRequest.builder(client(), id);
        }

        /** Get a capacity policy. {@code GET /guardrails/policies/capacity/{id}} */
        public final GetCapacityPolicyRequest.Builder getCapacityPolicy(String id) {
            return GetCapacityPolicyRequest.builder(client(), id);
        }

        /** Get a model availability policy. {@code GET /guardrails/policies/model-availability/{id}} */
        public final GetModelAvailabilityPolicyRequest.Builder getModelAvailabilityPolicy(String id) {
            return GetModelAvailabilityPolicyRequest.builder(client(), id);
        }

        /** Get a moderation policy. {@code GET /guardrails/policies/moderation/{id}} */
        public final GetModerationPolicyRequest.Builder getModerationPolicy(String id) {
            return GetModerationPolicyRequest.builder(client(), id);
        }

        /** List workspace-wide policies. {@code GET /guardrails/policies/account} */
        public final ListAccountPoliciesRequest.Builder listAccountPolicies() {
            return ListAccountPoliciesRequest.builder(client());
        }

        /** List budget policies. {@code GET /guardrails/policies/budget} */
        public final ListBudgetPoliciesRequest.Builder listBudgetPolicies() {
            return ListBudgetPoliciesRequest.builder(client());
        }

        /** List capacity policies. {@code GET /guardrails/policies/capacity} */
        public final ListCapacityPoliciesRequest.Builder listCapacityPolicies() {
            return ListCapacityPoliciesRequest.builder(client());
        }

        /** List model availability policies. {@code GET /guardrails/policies/model-availability} */
        public final ListModelAvailabilityPoliciesRequest.Builder listModelAvailabilityPolicies() {
            return ListModelAvailabilityPoliciesRequest.builder(client());
        }

        /** List moderation policies. {@code GET /guardrails/policies/moderation} */
        public final ListModerationPoliciesRequest.Builder listModerationPolicies() {
            return ListModerationPoliciesRequest.builder(client());
        }

        /** Get a member policy assignment. {@code GET /guardrails/policies/assignments/members/{member_id}} */
        public final GetMemberPolicyAssignmentRequest.Builder memberPolicyAssignment(String memberId) {
            return GetMemberPolicyAssignmentRequest.builder(client(), memberId);
        }

        /** Get a SCIM group policy assignment. {@code GET /guardrails/policies/assignments/scim-groups/{mapping_id}} */
        public final GetScimGroupPolicyAssignmentRequest.Builder scimGroupPolicyAssignment(String mappingId) {
            return GetScimGroupPolicyAssignmentRequest.builder(client(), mappingId);
        }

        /** List SCIM group policy assignments. {@code GET /guardrails/policies/assignments/scim-groups} */
        public final ListScimGroupPolicyAssignmentsRequest.Builder scimGroupPolicyAssignments() {
            return ListScimGroupPolicyAssignmentsRequest.builder(client());
        }

        /** List opt-outs from a SCIM group policy assignment. {@code GET /guardrails/policies/assignments/scim-groups/{mapping_id}/opt-outs} */
        public final ListScimGroupPolicyOptOutsRequest.Builder scimGroupPolicyOptOuts(String mappingId) {
            return ListScimGroupPolicyOptOutsRequest.builder(client(), mappingId);
        }

        /** Update a workspace-wide policy. {@code PUT /guardrails/policies/account/{id}} */
        public final UpdateAccountPolicyRequest.Builder updateAccountPolicy(String id) {
            return UpdateAccountPolicyRequest.builder(client(), id);
        }

        /** Update a budget policy. {@code PUT /guardrails/policies/budget/{id}} */
        public final UpdateBudgetPolicyRequest.Builder updateBudgetPolicy(String id) {
            return UpdateBudgetPolicyRequest.builder(client(), id);
        }

        /** Update a capacity policy. {@code PUT /guardrails/policies/capacity/{id}} */
        public final UpdateCapacityPolicyRequest.Builder updateCapacityPolicy(String id) {
            return UpdateCapacityPolicyRequest.builder(client(), id);
        }

        /** Update a model availability policy. {@code PUT /guardrails/policies/model-availability/{id}} */
        public final UpdateModelAvailabilityPolicyRequest.Builder updateModelAvailabilityPolicy(String id) {
            return UpdateModelAvailabilityPolicyRequest.builder(client(), id);
        }

        /** Update a moderation policy. {@code PUT /guardrails/policies/moderation/{id}} */
        public final UpdateModerationPolicyRequest.Builder updateModerationPolicy(String id) {
            return UpdateModerationPolicyRequest.builder(client(), id);
        }

        /** Update a SCIM group policy assignment. {@code PATCH /guardrails/policies/assignments/scim-groups/{mapping_id}} */
        public final UpdateScimGroupPolicyAssignmentRequest.Builder updateScimGroupPolicyAssignment(String mappingId) {
            return UpdateScimGroupPolicyAssignmentRequest.builder(client(), mappingId);
        }
    }

    /** @return the {@code guardrails} operations */
    public final GuardrailsEndpoints guardrails() {
        return new GuardrailsEndpoints();
    }

    /** The {@code guardrails} operations. */
    public final class GuardrailsEndpoints {
        private GuardrailsEndpoints() {
        }

        /** List all key assignments. {@code GET /guardrails/assignments/keys} */
        public final ListKeyAssignmentsRequest.Builder allKeyAssignments() {
            return ListKeyAssignmentsRequest.builder(client());
        }

        /** List all member assignments. {@code GET /guardrails/assignments/members} */
        public final ListMemberAssignmentsRequest.Builder allMemberAssignments() {
            return ListMemberAssignmentsRequest.builder(client());
        }

        /** Bulk assign keys to a guardrail. {@code POST /guardrails/{id}/assignments/keys} */
        public final BulkAssignKeysToGuardrailRequest.Builder assignKeys(String id) {
            return BulkAssignKeysToGuardrailRequest.builder(client(), id);
        }

        /** Bulk assign members to a guardrail. {@code POST /guardrails/{id}/assignments/members} */
        public final BulkAssignMembersToGuardrailRequest.Builder assignMembers(String id) {
            return BulkAssignMembersToGuardrailRequest.builder(client(), id);
        }

        /** Create a guardrail. {@code POST /guardrails} */
        public final CreateGuardrailRequest.Builder create() {
            return CreateGuardrailRequest.builder(client());
        }

        /** Delete a guardrail. {@code DELETE /guardrails/{id}} */
        public final DeleteGuardrailRequest.Builder delete(String id) {
            return DeleteGuardrailRequest.builder(client(), id);
        }

        /** Get a guardrail. {@code GET /guardrails/{id}} */
        public final GetGuardrailRequest.Builder get(String id) {
            return GetGuardrailRequest.builder(client(), id);
        }

        /** List key assignments for a guardrail. {@code GET /guardrails/{id}/assignments/keys} */
        public final ListGuardrailKeyAssignmentsRequest.Builder keyAssignments(String id) {
            return ListGuardrailKeyAssignmentsRequest.builder(client(), id);
        }

        /** List guardrails. {@code GET /guardrails} */
        public final ListGuardrailsRequest.Builder list() {
            return ListGuardrailsRequest.builder(client());
        }

        /** List member assignments for a guardrail. {@code GET /guardrails/{id}/assignments/members} */
        public final ListGuardrailMemberAssignmentsRequest.Builder memberAssignments(String id) {
            return ListGuardrailMemberAssignmentsRequest.builder(client(), id);
        }

        /** Bulk unassign keys from a guardrail. {@code POST /guardrails/{id}/assignments/keys/remove} */
        public final BulkUnassignKeysFromGuardrailRequest.Builder unassignKeys(String id) {
            return BulkUnassignKeysFromGuardrailRequest.builder(client(), id);
        }

        /** Bulk unassign members from a guardrail. {@code POST /guardrails/{id}/assignments/members/remove} */
        public final BulkUnassignMembersFromGuardrailRequest.Builder unassignMembers(String id) {
            return BulkUnassignMembersFromGuardrailRequest.builder(client(), id);
        }

        /** Update a guardrail. {@code PATCH /guardrails/{id}} */
        public final UpdateGuardrailRequest.Builder update(String id) {
            return UpdateGuardrailRequest.builder(client(), id);
        }
    }

    /** @return the {@code images} operations */
    public final ImagesEndpoints images() {
        return new ImagesEndpoints();
    }

    /** The {@code images} operations. */
    public final class ImagesEndpoints {
        private ImagesEndpoints() {
        }

        /** Create an image generation job. {@code POST /images/jobs} */
        public final CreateImagesJobsRequest.Builder createJob() {
            return CreateImagesJobsRequest.builder(client());
        }

        /** Generate an image. {@code POST /images} */
        public final CreateImagesRequest.Builder generate() {
            return CreateImagesRequest.builder(client());
        }

        /** Generate an image (OpenAI-compatible alias). {@code POST /images/generations} */
        public final CreateImagesGenerationsRequest.Builder generateOpenAiCompatible() {
            return CreateImagesGenerationsRequest.builder(client());
        }

        /** Poll an image generation job. {@code GET /images/jobs/{jobId}} */
        public final ListImagesJobsRequest.Builder job(String jobId) {
            return ListImagesJobsRequest.builder(client(), jobId);
        }

        /** List endpoints for an image model. {@code GET /images/models/{author}/{slug}/endpoints} */
        public final ListImageModelEndpointsRequest.Builder modelEndpoints(String author, String slug) {
            return ListImageModelEndpointsRequest.builder(client(), author, slug);
        }

        /** List endpoints for an image model. {@code GET /images/models/{author}/{slug}/endpoints} */
        public final ListImageModelEndpointsRequest.Builder modelEndpoints(String modelId) {
            return ListImageModelEndpointsRequest.builder(client(), Json.author(modelId), Json.slug(modelId));
        }

        /** List image generation models. {@code GET /images/models} */
        public final ListImageModelsRequest.Builder models() {
            return ListImageModelsRequest.builder(client());
        }
    }

    /** @return the {@code keys} operations */
    public final KeysEndpoints keys() {
        return new KeysEndpoints();
    }

    /** The {@code keys} operations. */
    public final class KeysEndpoints {
        private KeysEndpoints() {
        }

        /** Create a new API key. {@code POST /keys} */
        public final CreateKeysRequest.Builder create() {
            return CreateKeysRequest.builder(client());
        }

        /** Delete an API key. {@code DELETE /keys/{hash}} */
        public final DeleteKeysRequest.Builder delete(String hash) {
            return DeleteKeysRequest.builder(client(), hash);
        }

        /** Get a single API key. {@code GET /keys/{hash}} */
        public final GetKeyRequest.Builder get(String hash) {
            return GetKeyRequest.builder(client(), hash);
        }

        /** List API keys. {@code GET /keys} */
        public final ListKeysRequest.Builder list() {
            return ListKeysRequest.builder(client());
        }

        /** Update an API key. {@code PATCH /keys/{hash}} */
        public final UpdateKeysRequest.Builder update(String hash) {
            return UpdateKeysRequest.builder(client(), hash);
        }
    }

    /** @return the {@code observability} operations */
    public final ObservabilityEndpoints observability() {
        return new ObservabilityEndpoints();
    }

    /** The {@code observability} operations. */
    public final class ObservabilityEndpoints {
        private ObservabilityEndpoints() {
        }

        /** @return the {@code observability.destinations} operations */
        public final DestinationsEndpoints destinations() {
            return new DestinationsEndpoints();
        }

        /** The {@code observability.destinations} operations. */
        public final class DestinationsEndpoints {
            private DestinationsEndpoints() {
            }

            /** Create an observability destination. {@code POST /observability/destinations} */
            public final CreateObservabilityDestinationRequest.Builder create() {
                return CreateObservabilityDestinationRequest.builder(client());
            }

            /** Delete an observability destination. {@code DELETE /observability/destinations/{id}} */
            public final DeleteObservabilityDestinationRequest.Builder delete(String id) {
                return DeleteObservabilityDestinationRequest.builder(client(), id);
            }

            /** Get an observability destination. {@code GET /observability/destinations/{id}} */
            public final GetObservabilityDestinationRequest.Builder get(String id) {
                return GetObservabilityDestinationRequest.builder(client(), id);
            }

            /** List observability destinations. {@code GET /observability/destinations} */
            public final ListObservabilityDestinationsRequest.Builder list() {
                return ListObservabilityDestinationsRequest.builder(client());
            }

            /** Update an observability destination. {@code PATCH /observability/destinations/{id}} */
            public final UpdateObservabilityDestinationRequest.Builder update(String id) {
                return UpdateObservabilityDestinationRequest.builder(client(), id);
            }
        }
    }

    /** @return the {@code organization} operations */
    public final OrganizationEndpoints organization() {
        return new OrganizationEndpoints();
    }

    /** The {@code organization} operations. */
    public final class OrganizationEndpoints {
        private OrganizationEndpoints() {
        }

        /** List organization members. {@code GET /organization/members} */
        public final ListOrganizationMembersRequest.Builder members() {
            return ListOrganizationMembersRequest.builder(client());
        }

        /** @return the {@code organization.settings} operations */
        public final SettingsEndpoints settings() {
            return new SettingsEndpoints();
        }

        /** The {@code organization.settings} operations. */
        public final class SettingsEndpoints {
            private SettingsEndpoints() {
            }

            /** Get organization settings. {@code GET /organization/settings} */
            public final GetOrganizationSettingsRequest.Builder get() {
                return GetOrganizationSettingsRequest.builder(client());
            }

            /** Update organization settings. {@code PATCH /organization/settings} */
            public final UpdateOrganizationSettingsRequest.Builder update() {
                return UpdateOrganizationSettingsRequest.builder(client());
            }
        }
    }

    /** @return the {@code presets} operations */
    public final PresetsEndpoints presets() {
        return new PresetsEndpoints();
    }

    /** The {@code presets} operations. */
    public final class PresetsEndpoints {
        private PresetsEndpoints() {
        }

        /** Delete a preset. {@code DELETE /presets/{slug}} */
        public final DeletePresetRequest.Builder delete(String slug) {
            return DeletePresetRequest.builder(client(), slug);
        }

        /** Get a preset. {@code GET /presets/{slug}} */
        public final GetPresetRequest.Builder get(String slug) {
            return GetPresetRequest.builder(client(), slug);
        }

        /** List presets. {@code GET /presets} */
        public final ListPresetsRequest.Builder list() {
            return ListPresetsRequest.builder(client());
        }

        /** Restore a preset. {@code POST /presets/{slug}/restore} */
        public final RestorePresetRequest.Builder restore(String slug) {
            return RestorePresetRequest.builder(client(), slug);
        }

        /** Create a preset from a chat-completions request body. {@code POST /presets/{slug}/chat/completions} */
        public final CreatePresetsChatCompletionsRequest.Builder upsertFromChat(String slug) {
            return CreatePresetsChatCompletionsRequest.builder(client(), slug);
        }

        /** Create a preset from a messages request body. {@code POST /presets/{slug}/messages} */
        public final CreatePresetsMessagesRequest.Builder upsertFromMessages(String slug) {
            return CreatePresetsMessagesRequest.builder(client(), slug);
        }

        /** Create a preset from a responses request body. {@code POST /presets/{slug}/responses} */
        public final CreatePresetsResponsesRequest.Builder upsertFromResponses(String slug) {
            return CreatePresetsResponsesRequest.builder(client(), slug);
        }

        /** Get a specific version of a preset. {@code GET /presets/{slug}/versions/{version}} */
        public final GetPresetVersionRequest.Builder version(String slug, String version) {
            return GetPresetVersionRequest.builder(client(), slug, version);
        }

        /** List versions of a preset. {@code GET /presets/{slug}/versions} */
        public final ListPresetVersionsRequest.Builder versions(String slug) {
            return ListPresetVersionsRequest.builder(client(), slug);
        }
    }

    /** @return the {@code privateEndpoints} operations */
    public final PrivateEndpointsEndpoints privateEndpoints() {
        return new PrivateEndpointsEndpoints();
    }

    /** The {@code privateEndpoints} operations. */
    public final class PrivateEndpointsEndpoints {
        private PrivateEndpointsEndpoints() {
        }

        /** Activate a validated private endpoint. {@code POST /private-endpoints/{id}/activate} */
        public final ActivatePrivateEndpointRequest.Builder activate(String id) {
            return ActivatePrivateEndpointRequest.builder(client(), id);
        }

        /** Create a private endpoint. {@code POST /private-endpoints} */
        public final CreatePrivateEndpointRequest.Builder create() {
            return CreatePrivateEndpointRequest.builder(client());
        }

        /** Delete a private endpoint. {@code DELETE /private-endpoints/{id}} */
        public final DeletePrivateEndpointRequest.Builder delete(String id) {
            return DeletePrivateEndpointRequest.builder(client(), id);
        }

        /** Disable a private endpoint. {@code POST /private-endpoints/{id}/disable} */
        public final DisablePrivateEndpointRequest.Builder disable(String id) {
            return DisablePrivateEndpointRequest.builder(client(), id);
        }

        /** Enable a private endpoint. {@code POST /private-endpoints/{id}/enable} */
        public final EnablePrivateEndpointRequest.Builder enable(String id) {
            return EnablePrivateEndpointRequest.builder(client(), id);
        }

        /** Get a private endpoint. {@code GET /private-endpoints/{id}} */
        public final GetPrivateEndpointRequest.Builder get(String id) {
            return GetPrivateEndpointRequest.builder(client(), id);
        }

        /** List private endpoints. {@code GET /private-endpoints} */
        public final ListPrivateEndpointsRequest.Builder list() {
            return ListPrivateEndpointsRequest.builder(client());
        }

        /** Update a private endpoint. {@code PATCH /private-endpoints/{id}} */
        public final UpdatePrivateEndpointRequest.Builder update(String id) {
            return UpdatePrivateEndpointRequest.builder(client(), id);
        }

        /** Validate a draft private endpoint. {@code POST /private-endpoints/{id}/validate} */
        public final ValidatePrivateEndpointRequest.Builder validate(String id) {
            return ValidatePrivateEndpointRequest.builder(client(), id);
        }
    }

    /** @return the {@code privateProviders} operations */
    public final PrivateProvidersEndpoints privateProviders() {
        return new PrivateProvidersEndpoints();
    }

    /** The {@code privateProviders} operations. */
    public final class PrivateProvidersEndpoints {
        private PrivateProvidersEndpoints() {
        }

        /** Create a private provider. {@code POST /private-providers} */
        public final CreatePrivateProviderRequest.Builder create() {
            return CreatePrivateProviderRequest.builder(client());
        }

        /** Delete a private provider. {@code DELETE /private-providers/{slug}} */
        public final DeletePrivateProviderRequest.Builder delete(String slug) {
            return DeletePrivateProviderRequest.builder(client(), slug);
        }

        /** Get a private provider. {@code GET /private-providers/{slug}} */
        public final GetPrivateProviderRequest.Builder get(String slug) {
            return GetPrivateProviderRequest.builder(client(), slug);
        }

        /** List private providers. {@code GET /private-providers} */
        public final ListPrivateProvidersRequest.Builder list() {
            return ListPrivateProvidersRequest.builder(client());
        }

        /** Update a private provider. {@code PATCH /private-providers/{slug}} */
        public final UpdatePrivateProviderRequest.Builder update(String slug) {
            return UpdatePrivateProviderRequest.builder(client(), slug);
        }
    }

    /** @return the {@code providerApi} operations */
    public final ProviderApiEndpoints providerApi() {
        return new ProviderApiEndpoints();
    }

    /** The {@code providerApi} operations. */
    public final class ProviderApiEndpoints {
        private ProviderApiEndpoints() {
        }

        /** List provider team members. {@code GET /providers/{provider_slug}/members} */
        public final ListProviderMembersRequest.Builder members(String providerSlug) {
            return ListProviderMembersRequest.builder(client(), providerSlug);
        }
    }

    /** @return the {@code providerRouting} operations */
    public final ProviderRoutingEndpoints providerRouting() {
        return new ProviderRoutingEndpoints();
    }

    /** The {@code providerRouting} operations. */
    public final class ProviderRoutingEndpoints {
        private ProviderRoutingEndpoints() {
        }

        /** Delete a workspace provider routing configuration. {@code DELETE /routing/provider-configs/{workspace_id}} */
        public final DeleteProviderRoutingConfigRequest.Builder delete(String workspaceId) {
            return DeleteProviderRoutingConfigRequest.builder(client(), workspaceId);
        }

        /** Get a workspace provider routing configuration. {@code GET /routing/provider-configs/{workspace_id}} */
        public final GetProviderRoutingConfigRequest.Builder get(String workspaceId) {
            return GetProviderRoutingConfigRequest.builder(client(), workspaceId);
        }

        /** List provider routing configurations. {@code GET /routing/provider-configs} */
        public final ListProviderRoutingConfigsRequest.Builder list() {
            return ListProviderRoutingConfigsRequest.builder(client());
        }

        /** Create or update a workspace provider routing configuration. {@code PATCH /routing/provider-configs/{workspace_id}} */
        public final UpdateProviderRoutingConfigRequest.Builder update(String workspaceId) {
            return UpdateProviderRoutingConfigRequest.builder(client(), workspaceId);
        }
    }

    /** @return the {@code realtime} operations */
    public final RealtimeEndpoints realtime() {
        return new RealtimeEndpoints();
    }

    /** The {@code realtime} operations. */
    public final class RealtimeEndpoints {
        private RealtimeEndpoints() {
        }

        /** Get a realtime model. {@code GET /api/alpha/realtime/models/{author}/{slug}} */
        public final GetRealtimeModelRequest.Builder model(String author, String slug) {
            return GetRealtimeModelRequest.builder(alphaClient(), author, slug);
        }

        /** Get a realtime model. {@code GET /api/alpha/realtime/models/{author}/{slug}} */
        public final GetRealtimeModelRequest.Builder model(String modelId) {
            return GetRealtimeModelRequest.builder(alphaClient(), Json.author(modelId), Json.slug(modelId));
        }

        /** List realtime models. {@code GET /api/alpha/realtime/models} */
        public final ListRealtimeModelsRequest.Builder models() {
            return ListRealtimeModelsRequest.builder(alphaClient());
        }
    }

    /** @return the {@code scim} operations */
    public final ScimEndpoints scim() {
        return new ScimEndpoints();
    }

    /** The {@code scim} operations. */
    public final class ScimEndpoints {
        private ScimEndpoints() {
        }

        /** Create a SCIM group mapping. {@code POST /scim/group-mappings} */
        public final CreateScimGroupMappingRequest.Builder createGroupMapping() {
            return CreateScimGroupMappingRequest.builder(client());
        }

        /** Create a SCIM organization role mapping. {@code POST /scim/organization-role-mappings} */
        public final CreateScimOrganizationRoleMappingRequest.Builder createOrganizationRoleMapping() {
            return CreateScimOrganizationRoleMappingRequest.builder(client());
        }

        /** Delete a SCIM group mapping. {@code DELETE /scim/group-mappings/{id}} */
        public final DeleteScimGroupMappingRequest.Builder deleteGroupMapping(String id) {
            return DeleteScimGroupMappingRequest.builder(client(), id);
        }

        /** Delete a SCIM organization role mapping. {@code DELETE /scim/organization-role-mappings/{id}} */
        public final DeleteScimOrganizationRoleMappingRequest.Builder deleteOrganizationRoleMapping(String id) {
            return DeleteScimOrganizationRoleMappingRequest.builder(client(), id);
        }

        /** Get a SCIM group mapping. {@code GET /scim/group-mappings/{id}} */
        public final GetScimGroupMappingRequest.Builder groupMapping(String id) {
            return GetScimGroupMappingRequest.builder(client(), id);
        }

        /** List SCIM group mappings. {@code GET /scim/group-mappings} */
        public final ListScimGroupMappingsRequest.Builder groupMappings() {
            return ListScimGroupMappingsRequest.builder(client());
        }

        /** List SCIM groups. {@code GET /scim/groups} */
        public final ListScimGroupsRequest.Builder groups() {
            return ListScimGroupsRequest.builder(client());
        }

        /** List SCIM organization role mappings. {@code GET /scim/organization-role-mappings} */
        public final ListScimOrganizationRoleMappingsRequest.Builder organizationRoleMappings() {
            return ListScimOrganizationRoleMappingsRequest.builder(client());
        }

        /** Start a SCIM directory sync. {@code POST /scim/sync-jobs} */
        public final CreateScimSyncJobRequest.Builder startSyncJob() {
            return CreateScimSyncJobRequest.builder(client());
        }

        /** Get SCIM directory sync status. {@code GET /scim/sync-jobs/{id}} */
        public final GetScimSyncJobRequest.Builder syncJob(String id) {
            return GetScimSyncJobRequest.builder(client(), id);
        }

        /** Update a SCIM group mapping. {@code PATCH /scim/group-mappings/{id}} */
        public final UpdateScimGroupMappingRequest.Builder updateGroupMapping(String id) {
            return UpdateScimGroupMappingRequest.builder(client(), id);
        }
    }

    /** @return the {@code serverTools} operations */
    public final ServerToolsEndpoints serverTools() {
        return new ServerToolsEndpoints();
    }

    /** The {@code serverTools} operations. */
    public final class ServerToolsEndpoints {
        private ServerToolsEndpoints() {
        }

        /** Get a server tool. {@code GET /tools/{name}} */
        public final GetToolRequest.Builder get(String name) {
            return GetToolRequest.builder(client(), name);
        }

        /** List server tools. {@code GET /tools} */
        public final ListToolsRequest.Builder list() {
            return ListToolsRequest.builder(client());
        }
    }

    /** @return the {@code shadowRouting} operations */
    public final ShadowRoutingEndpoints shadowRouting() {
        return new ShadowRoutingEndpoints();
    }

    /** The {@code shadowRouting} operations. */
    public final class ShadowRoutingEndpoints {
        private ShadowRoutingEndpoints() {
        }

        /** Create a shadow rule. {@code POST /routing/shadow-rules} */
        public final CreateShadowRuleRequest.Builder create() {
            return CreateShadowRuleRequest.builder(client());
        }

        /** Delete a shadow rule. {@code DELETE /routing/shadow-rules/{id}} */
        public final DeleteShadowRuleRequest.Builder delete(String id) {
            return DeleteShadowRuleRequest.builder(client(), id);
        }

        /** Get a shadow rule. {@code GET /routing/shadow-rules/{id}} */
        public final GetShadowRuleRequest.Builder get(String id) {
            return GetShadowRuleRequest.builder(client(), id);
        }

        /** List shadow rules. {@code GET /routing/shadow-rules} */
        public final ListShadowRulesRequest.Builder list() {
            return ListShadowRulesRequest.builder(client());
        }

        /** List shadow rules. {@code GET /routing/shadow-rules} */
        public final ListShadowRulesRequest.Builder list(String workspaceId) {
            return ListShadowRulesRequest.builder(client()).workspaceId(workspaceId);
        }

        /** List shadow rule targets. {@code GET /routing/shadow-rules/targets} */
        public final ListShadowRuleTargetsRequest.Builder targets() {
            return ListShadowRuleTargetsRequest.builder(client());
        }

        /** List shadow rule targets. {@code GET /routing/shadow-rules/targets} */
        public final ListShadowRuleTargetsRequest.Builder targets(String workspaceId) {
            return ListShadowRuleTargetsRequest.builder(client()).workspaceId(workspaceId);
        }

        /** Update a shadow rule. {@code PATCH /routing/shadow-rules/{id}} */
        public final UpdateShadowRuleRequest.Builder update(String id) {
            return UpdateShadowRuleRequest.builder(client(), id);
        }
    }

    /** @return the {@code threeD} operations */
    public final ThreeDEndpoints threeD() {
        return new ThreeDEndpoints();
    }

    /** The {@code threeD} operations. */
    public final class ThreeDEndpoints {
        private ThreeDEndpoints() {
        }

        /** Submit a 3D generation job. {@code POST /api/alpha/3d} */
        public final Create3dGenerationRequest.Builder generate() {
            return Create3dGenerationRequest.builder(alphaClient());
        }

        /** Poll a 3D generation job. {@code GET /api/alpha/3d/{id}} */
        public final Get3dGenerationRequest.Builder job(String id) {
            return Get3dGenerationRequest.builder(alphaClient(), id);
        }

        /** List 3D generation models. {@code GET /api/alpha/3d/models} */
        public final List3dModelsRequest.Builder models() {
            return List3dModelsRequest.builder(alphaClient());
        }
    }

    /** @return the {@code vault} operations */
    public final VaultEndpoints vault() {
        return new VaultEndpoints();
    }

    /** The {@code vault} operations. */
    public final class VaultEndpoints {
        private VaultEndpoints() {
        }

        /** Copy workspace secrets to an intern. {@code POST /vault/interns/{internId}/secrets/copy} */
        public final CopyVaultSecretsToInternRequest.Builder copySecretsToIntern(String internId) {
            return CopyVaultSecretsToInternRequest.builder(client(), internId);
        }

        /** Delete a workspace secret. {@code DELETE /vault/secrets/{name}} */
        public final DeleteVaultSecretRequest.Builder delete(String name) {
            return DeleteVaultSecretRequest.builder(client(), name);
        }

        /** Delete an intern secret. {@code DELETE /vault/interns/{internId}/secrets/{name}} */
        public final DeleteInternVaultSecretRequest.Builder deleteInternSecret(String internId, String name) {
            return DeleteInternVaultSecretRequest.builder(client(), internId, name);
        }

        /** List the secrets an intern receives. {@code GET /vault/interns/{internId}/effective-secrets} */
        public final ListInternEffectiveVaultSecretsRequest.Builder effectiveInternSecrets(String internId) {
            return ListInternEffectiveVaultSecretsRequest.builder(client(), internId);
        }

        /** List the connections an intern can use. {@code GET /vault/interns/{internId}/connections} */
        public final ListInternConnectionsRequest.Builder internConnections(String internId) {
            return ListInternConnectionsRequest.builder(client(), internId);
        }

        /** List intern secrets. {@code GET /vault/interns/{internId}/secrets} */
        public final ListInternVaultSecretsRequest.Builder internSecrets(String internId) {
            return ListInternVaultSecretsRequest.builder(client(), internId);
        }

        /** List workspace secrets. {@code GET /vault/secrets} */
        public final ListVaultSecretsRequest.Builder list() {
            return ListVaultSecretsRequest.builder(client());
        }

        /** Store a workspace secret. {@code PUT /vault/secrets/{name}} */
        public final StoreVaultSecretRequest.Builder store(String name) {
            return StoreVaultSecretRequest.builder(client(), name);
        }

        /** Store an intern secret. {@code PUT /vault/interns/{internId}/secrets/{name}} */
        public final StoreInternVaultSecretRequest.Builder storeInternSecret(String internId, String name) {
            return StoreInternVaultSecretRequest.builder(client(), internId, name);
        }
    }

    /** @return the {@code videos} operations */
    public final VideosEndpoints videos() {
        return new VideosEndpoints();
    }

    /** The {@code videos} operations. */
    public final class VideosEndpoints {
        private VideosEndpoints() {
        }

        /** Submit a video generation request. {@code POST /videos} */
        public final CreateVideosRequest.Builder generate() {
            return CreateVideosRequest.builder(client());
        }

        /** Poll video generation status. {@code GET /videos/{jobId}} */
        public final GetVideosRequest.Builder job(String jobId) {
            return GetVideosRequest.builder(client(), jobId);
        }

        /** Download generated video content. {@code GET /videos/{jobId}/content} */
        public final ListVideosContentRequest.Builder jobContent(String jobId) {
            return ListVideosContentRequest.builder(client(), jobId);
        }

        /** List all video generation models. {@code GET /videos/models} */
        public final ListVideosModelsRequest.Builder models() {
            return ListVideosModelsRequest.builder(client());
        }
    }

    /** @return the {@code workspaces} operations */
    public final WorkspacesEndpoints workspaces() {
        return new WorkspacesEndpoints();
    }

    /** The {@code workspaces} operations. */
    public final class WorkspacesEndpoints {
        private WorkspacesEndpoints() {
        }

        /** Bulk add members to a workspace. {@code POST /workspaces/{id}/members/add} */
        public final BulkAddWorkspaceMembersRequest.Builder addMembers(String id) {
            return BulkAddWorkspaceMembersRequest.builder(client(), id);
        }

        /** Get a workspace budget. {@code GET /workspaces/{workspace_ref}/budgets/{interval}} */
        public final GetWorkspaceBudgetRequest.Builder budget(String workspaceRef, String interval) {
            return GetWorkspaceBudgetRequest.builder(client(), workspaceRef, interval);
        }

        /** List workspace budgets. {@code GET /workspaces/{workspace_ref}/budgets} */
        public final ListWorkspaceBudgetsRequest.Builder budgets(String workspaceRef) {
            return ListWorkspaceBudgetsRequest.builder(client(), workspaceRef);
        }

        /** Create a workspace. {@code POST /workspaces} */
        public final CreateWorkspaceRequest.Builder create() {
            return CreateWorkspaceRequest.builder(client());
        }

        /** Delete a workspace. {@code DELETE /workspaces/{id}} */
        public final DeleteWorkspaceRequest.Builder delete(String id) {
            return DeleteWorkspaceRequest.builder(client(), id);
        }

        /** Delete a workspace budget. {@code DELETE /workspaces/{workspace_ref}/budgets/{interval}} */
        public final DeleteWorkspaceBudgetRequest.Builder deleteBudget(String workspaceRef, String interval) {
            return DeleteWorkspaceBudgetRequest.builder(client(), workspaceRef, interval);
        }

        /** Get a workspace. {@code GET /workspaces/{id}} */
        public final GetWorkspaceRequest.Builder get(String id) {
            return GetWorkspaceRequest.builder(client(), id);
        }

        /** List workspaces. {@code GET /workspaces} */
        public final ListWorkspacesRequest.Builder list() {
            return ListWorkspacesRequest.builder(client());
        }

        /** List workspace members. {@code GET /workspaces/{id}/members} */
        public final ListWorkspaceMembersRequest.Builder members(String id) {
            return ListWorkspaceMembersRequest.builder(client(), id);
        }

        /** Bulk remove members from a workspace. {@code POST /workspaces/{id}/members/remove} */
        public final BulkRemoveWorkspaceMembersRequest.Builder removeMembers(String id) {
            return BulkRemoveWorkspaceMembersRequest.builder(client(), id);
        }

        /** Update a workspace. {@code PATCH /workspaces/{id}} */
        public final UpdateWorkspaceRequest.Builder update(String id) {
            return UpdateWorkspaceRequest.builder(client(), id);
        }

        /** Create or update a workspace budget. {@code PUT /workspaces/{workspace_ref}/budgets/{interval}} */
        public final UpsertWorkspaceBudgetRequest.Builder upsertBudget(String workspaceRef, String interval) {
            return UpsertWorkspaceBudgetRequest.builder(client(), workspaceRef, interval);
        }
    }
}
