// Generated from C:/Users/Ali/IdeaProjects/11111111111111111111111111/src/TSParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link TSParser}.
 */
public interface TSParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link TSParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(TSParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(TSParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImportStat}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterImportStat(TSParser.ImportStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImportStat}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitImportStat(TSParser.ImportStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterClassDecl(TSParser.ClassDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitClassDecl(TSParser.ClassDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ComponentDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterComponentDecl(TSParser.ComponentDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ComponentDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitComponentDecl(TSParser.ComponentDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FunctionDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDecl(TSParser.FunctionDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FunctionDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDecl(TSParser.FunctionDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrowFun}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterArrowFun(TSParser.ArrowFunContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrowFun}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitArrowFun(TSParser.ArrowFunContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VariableDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterVariableDecl(TSParser.VariableDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VariableDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitVariableDecl(TSParser.VariableDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrayDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterArrayDecl(TSParser.ArrayDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrayDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitArrayDecl(TSParser.ArrayDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TupleDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterTupleDecl(TSParser.TupleDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TupleDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitTupleDecl(TSParser.TupleDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EnumDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterEnumDecl(TSParser.EnumDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EnumDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitEnumDecl(TSParser.EnumDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FunctionCallStatement}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCallStatement(TSParser.FunctionCallStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FunctionCallStatement}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCallStatement(TSParser.FunctionCallStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ReturnStatement}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(TSParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ReturnStatement}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(TSParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code InterfaceDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceDecl(TSParser.InterfaceDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code InterfaceDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceDecl(TSParser.InterfaceDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterObjectDecl(TSParser.ObjectDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitObjectDecl(TSParser.ObjectDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ServiceDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterServiceDecl(TSParser.ServiceDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ServiceDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitServiceDecl(TSParser.ServiceDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#serviceDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterServiceDeclaration(TSParser.ServiceDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#serviceDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitServiceDeclaration(TSParser.ServiceDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#serviceBody}.
	 * @param ctx the parse tree
	 */
	void enterServiceBody(TSParser.ServiceBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#serviceBody}.
	 * @param ctx the parse tree
	 */
	void exitServiceBody(TSParser.ServiceBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#serviceProperty}.
	 * @param ctx the parse tree
	 */
	void enterServiceProperty(TSParser.ServicePropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#serviceProperty}.
	 * @param ctx the parse tree
	 */
	void exitServiceProperty(TSParser.ServicePropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarTypedDecl}
	 * labeled alternative in {@link TSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVarTypedDecl(TSParser.VarTypedDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarTypedDecl}
	 * labeled alternative in {@link TSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVarTypedDecl(TSParser.VarTypedDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarArrowFuncDecl}
	 * labeled alternative in {@link TSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVarArrowFuncDecl(TSParser.VarArrowFuncDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarArrowFuncDecl}
	 * labeled alternative in {@link TSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVarArrowFuncDecl(TSParser.VarArrowFuncDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarFuncDecl}
	 * labeled alternative in {@link TSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVarFuncDecl(TSParser.VarFuncDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarFuncDecl}
	 * labeled alternative in {@link TSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVarFuncDecl(TSParser.VarFuncDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#arrayDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterArrayDeclaration(TSParser.ArrayDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#arrayDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitArrayDeclaration(TSParser.ArrayDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#tupleDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterTupleDeclaration(TSParser.TupleDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#tupleDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitTupleDeclaration(TSParser.TupleDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#tupleType}.
	 * @param ctx the parse tree
	 */
	void enterTupleType(TSParser.TupleTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#tupleType}.
	 * @param ctx the parse tree
	 */
	void exitTupleType(TSParser.TupleTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#tupleValue}.
	 * @param ctx the parse tree
	 */
	void enterTupleValue(TSParser.TupleValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#tupleValue}.
	 * @param ctx the parse tree
	 */
	void exitTupleValue(TSParser.TupleValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#arrayValue}.
	 * @param ctx the parse tree
	 */
	void enterArrayValue(TSParser.ArrayValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#arrayValue}.
	 * @param ctx the parse tree
	 */
	void exitArrayValue(TSParser.ArrayValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclaration(TSParser.FunctionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclaration(TSParser.FunctionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void enterArrowFunction(TSParser.ArrowFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void exitArrowFunction(TSParser.ArrowFunctionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParamList}
	 * labeled alternative in {@link TSParser#parameterListOrSingle}.
	 * @param ctx the parse tree
	 */
	void enterParamList(TSParser.ParamListContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParamList}
	 * labeled alternative in {@link TSParser#parameterListOrSingle}.
	 * @param ctx the parse tree
	 */
	void exitParamList(TSParser.ParamListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SingleParam}
	 * labeled alternative in {@link TSParser#parameterListOrSingle}.
	 * @param ctx the parse tree
	 */
	void enterSingleParam(TSParser.SingleParamContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SingleParam}
	 * labeled alternative in {@link TSParser#parameterListOrSingle}.
	 * @param ctx the parse tree
	 */
	void exitSingleParam(TSParser.SingleParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void enterParameterList(TSParser.ParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void exitParameterList(TSParser.ParameterListContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(TSParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(TSParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#returnType}.
	 * @param ctx the parse tree
	 */
	void enterReturnType(TSParser.ReturnTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#returnType}.
	 * @param ctx the parse tree
	 */
	void exitReturnType(TSParser.ReturnTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void enterFunctionBody(TSParser.FunctionBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void exitFunctionBody(TSParser.FunctionBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCall(TSParser.FunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCall(TSParser.FunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#argumentList}.
	 * @param ctx the parse tree
	 */
	void enterArgumentList(TSParser.ArgumentListContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#argumentList}.
	 * @param ctx the parse tree
	 */
	void exitArgumentList(TSParser.ArgumentListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprIdentifier}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprIdentifier(TSParser.ExprIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprIdentifier}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprIdentifier(TSParser.ExprIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprNumber}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprNumber(TSParser.ExprNumberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprNumber}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprNumber(TSParser.ExprNumberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprString}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprString(TSParser.ExprStringContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprString}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprString(TSParser.ExprStringContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprTrue}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprTrue(TSParser.ExprTrueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprTrue}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprTrue(TSParser.ExprTrueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprFalse}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprFalse(TSParser.ExprFalseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprFalse}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprFalse(TSParser.ExprFalseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprNull}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprNull(TSParser.ExprNullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprNull}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprNull(TSParser.ExprNullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprThisAccess}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprThisAccess(TSParser.ExprThisAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprThisAccess}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprThisAccess(TSParser.ExprThisAccessContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprFunctionCall}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprFunctionCall(TSParser.ExprFunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprFunctionCall}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprFunctionCall(TSParser.ExprFunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprArray}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprArray(TSParser.ExprArrayContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprArray}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprArray(TSParser.ExprArrayContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#interfaceDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceDeclaration(TSParser.InterfaceDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#interfaceDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceDeclaration(TSParser.InterfaceDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#interfaceBody}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceBody(TSParser.InterfaceBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#interfaceBody}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceBody(TSParser.InterfaceBodyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PropertyMember}
	 * labeled alternative in {@link TSParser#interfaceMemberDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPropertyMember(TSParser.PropertyMemberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PropertyMember}
	 * labeled alternative in {@link TSParser#interfaceMemberDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPropertyMember(TSParser.PropertyMemberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MethodMember}
	 * labeled alternative in {@link TSParser#interfaceMemberDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMethodMember(TSParser.MethodMemberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MethodMember}
	 * labeled alternative in {@link TSParser#interfaceMemberDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMethodMember(TSParser.MethodMemberContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#propertySignature}.
	 * @param ctx the parse tree
	 */
	void enterPropertySignature(TSParser.PropertySignatureContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#propertySignature}.
	 * @param ctx the parse tree
	 */
	void exitPropertySignature(TSParser.PropertySignatureContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#methodSignature}.
	 * @param ctx the parse tree
	 */
	void enterMethodSignature(TSParser.MethodSignatureContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#methodSignature}.
	 * @param ctx the parse tree
	 */
	void exitMethodSignature(TSParser.MethodSignatureContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#enumDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterEnumDeclaration(TSParser.EnumDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#enumDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitEnumDeclaration(TSParser.EnumDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#enumBody}.
	 * @param ctx the parse tree
	 */
	void enterEnumBody(TSParser.EnumBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#enumBody}.
	 * @param ctx the parse tree
	 */
	void exitEnumBody(TSParser.EnumBodyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EnumValue}
	 * labeled alternative in {@link TSParser#enumMember}.
	 * @param ctx the parse tree
	 */
	void enterEnumValue(TSParser.EnumValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EnumValue}
	 * labeled alternative in {@link TSParser#enumMember}.
	 * @param ctx the parse tree
	 */
	void exitEnumValue(TSParser.EnumValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportStatement(TSParser.ImportStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportStatement(TSParser.ImportStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LibComponent}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void enterLibComponent(TSParser.LibComponentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LibComponent}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void exitLibComponent(TSParser.LibComponentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LibInjectable}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void enterLibInjectable(TSParser.LibInjectableContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LibInjectable}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void exitLibInjectable(TSParser.LibInjectableContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LibCommonModule}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void enterLibCommonModule(TSParser.LibCommonModuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LibCommonModule}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void exitLibCommonModule(TSParser.LibCommonModuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LibInput}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void enterLibInput(TSParser.LibInputContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LibInput}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void exitLibInput(TSParser.LibInputContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LibOutput}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void enterLibOutput(TSParser.LibOutputContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LibOutput}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void exitLibOutput(TSParser.LibOutputContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LibEventEmitter}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void enterLibEventEmitter(TSParser.LibEventEmitterContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LibEventEmitter}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void exitLibEventEmitter(TSParser.LibEventEmitterContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LibIdentifier}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void enterLibIdentifier(TSParser.LibIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LibIdentifier}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 */
	void exitLibIdentifier(TSParser.LibIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#objectDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterObjectDeclaration(TSParser.ObjectDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#objectDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitObjectDeclaration(TSParser.ObjectDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclaration(TSParser.ClassDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclaration(TSParser.ClassDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBody(TSParser.ClassBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBody(TSParser.ClassBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterConstructorDeclaration(TSParser.ConstructorDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitConstructorDeclaration(TSParser.ConstructorDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPropertyDeclaration(TSParser.PropertyDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPropertyDeclaration(TSParser.PropertyDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMethodDeclaration(TSParser.MethodDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMethodDeclaration(TSParser.MethodDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#arrayInline}.
	 * @param ctx the parse tree
	 */
	void enterArrayInline(TSParser.ArrayInlineContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#arrayInline}.
	 * @param ctx the parse tree
	 */
	void exitArrayInline(TSParser.ArrayInlineContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#methodBody}.
	 * @param ctx the parse tree
	 */
	void enterMethodBody(TSParser.MethodBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#methodBody}.
	 * @param ctx the parse tree
	 */
	void exitMethodBody(TSParser.MethodBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#componentDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterComponentDeclaration(TSParser.ComponentDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#componentDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitComponentDeclaration(TSParser.ComponentDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void enterComponentBody(TSParser.ComponentBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void exitComponentBody(TSParser.ComponentBodyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SelectorProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterSelectorProp(TSParser.SelectorPropContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SelectorProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitSelectorProp(TSParser.SelectorPropContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StandaloneProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterStandaloneProp(TSParser.StandalonePropContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StandaloneProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitStandaloneProp(TSParser.StandalonePropContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TemplateProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterTemplateProp(TSParser.TemplatePropContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TemplateProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitTemplateProp(TSParser.TemplatePropContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StyleUrlsProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterStyleUrlsProp(TSParser.StyleUrlsPropContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StyleUrlsProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitStyleUrlsProp(TSParser.StyleUrlsPropContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StyleUrlProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterStyleUrlProp(TSParser.StyleUrlPropContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StyleUrlProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitStyleUrlProp(TSParser.StyleUrlPropContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImportsProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterImportsProp(TSParser.ImportsPropContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImportsProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitImportsProp(TSParser.ImportsPropContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#templateContent}.
	 * @param ctx the parse tree
	 */
	void enterTemplateContent(TSParser.TemplateContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#templateContent}.
	 * @param ctx the parse tree
	 */
	void exitTemplateContent(TSParser.TemplateContentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValString}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValString(TSParser.ValStringContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValString}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValString(TSParser.ValStringContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValIdentifier}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValIdentifier(TSParser.ValIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValIdentifier}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValIdentifier(TSParser.ValIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValNumber}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValNumber(TSParser.ValNumberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValNumber}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValNumber(TSParser.ValNumberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValTrue}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValTrue(TSParser.ValTrueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValTrue}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValTrue(TSParser.ValTrueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValFalse}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValFalse(TSParser.ValFalseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValFalse}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValFalse(TSParser.ValFalseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValNull}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValNull(TSParser.ValNullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValNull}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValNull(TSParser.ValNullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValArray}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValArray(TSParser.ValArrayContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValArray}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValArray(TSParser.ValArrayContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValCommonModule}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValCommonModule(TSParser.ValCommonModuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValCommonModule}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValCommonModule(TSParser.ValCommonModuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParsedArray}
	 * labeled alternative in {@link TSParser#array}.
	 * @param ctx the parse tree
	 */
	void enterParsedArray(TSParser.ParsedArrayContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParsedArray}
	 * labeled alternative in {@link TSParser#array}.
	 * @param ctx the parse tree
	 */
	void exitParsedArray(TSParser.ParsedArrayContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArryValue}
	 * labeled alternative in {@link TSParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void enterArryValue(TSParser.ArryValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArryValue}
	 * labeled alternative in {@link TSParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void exitArryValue(TSParser.ArryValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrayObject}
	 * labeled alternative in {@link TSParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void enterArrayObject(TSParser.ArrayObjectContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrayObject}
	 * labeled alternative in {@link TSParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void exitArrayObject(TSParser.ArrayObjectContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParsedObject}
	 * labeled alternative in {@link TSParser#object}.
	 * @param ctx the parse tree
	 */
	void enterParsedObject(TSParser.ParsedObjectContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParsedObject}
	 * labeled alternative in {@link TSParser#object}.
	 * @param ctx the parse tree
	 */
	void exitParsedObject(TSParser.ParsedObjectContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjField}
	 * labeled alternative in {@link TSParser#objectField}.
	 * @param ctx the parse tree
	 */
	void enterObjField(TSParser.ObjFieldContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjField}
	 * labeled alternative in {@link TSParser#objectField}.
	 * @param ctx the parse tree
	 */
	void exitObjField(TSParser.ObjFieldContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(TSParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(TSParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#htmlRules}.
	 * @param ctx the parse tree
	 */
	void enterHtmlRules(TSParser.HtmlRulesContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#htmlRules}.
	 * @param ctx the parse tree
	 */
	void exitHtmlRules(TSParser.HtmlRulesContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#htmlElements}.
	 * @param ctx the parse tree
	 */
	void enterHtmlElements(TSParser.HtmlElementsContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#htmlElements}.
	 * @param ctx the parse tree
	 */
	void exitHtmlElements(TSParser.HtmlElementsContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterHtmlElement(TSParser.HtmlElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitHtmlElement(TSParser.HtmlElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void enterHtmlContent(TSParser.HtmlContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void exitHtmlContent(TSParser.HtmlContentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BasicAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void enterBasicAttribute(TSParser.BasicAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BasicAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void exitBasicAttribute(TSParser.BasicAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BracketAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void enterBracketAttribute(TSParser.BracketAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BracketAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void exitBracketAttribute(TSParser.BracketAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FunctionAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void enterFunctionAttribute(TSParser.FunctionAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FunctionAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void exitFunctionAttribute(TSParser.FunctionAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NgForAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void enterNgForAttribute(TSParser.NgForAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NgForAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void exitNgForAttribute(TSParser.NgForAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NgIfAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void enterNgIfAttribute(TSParser.NgIfAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NgIfAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void exitNgIfAttribute(TSParser.NgIfAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#htmlChardata}.
	 * @param ctx the parse tree
	 */
	void enterHtmlChardata(TSParser.HtmlChardataContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#htmlChardata}.
	 * @param ctx the parse tree
	 */
	void exitHtmlChardata(TSParser.HtmlChardataContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#htmlMisc}.
	 * @param ctx the parse tree
	 */
	void enterHtmlMisc(TSParser.HtmlMiscContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#htmlMisc}.
	 * @param ctx the parse tree
	 */
	void exitHtmlMisc(TSParser.HtmlMiscContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSParser#htmlComment}.
	 * @param ctx the parse tree
	 */
	void enterHtmlComment(TSParser.HtmlCommentContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSParser#htmlComment}.
	 * @param ctx the parse tree
	 */
	void exitHtmlComment(TSParser.HtmlCommentContext ctx);
}